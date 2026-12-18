package net.womp.skill.identity.devils_contract;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.Tags;
import net.womp.skill.WOMPSkills;
import org.joml.Vector4f;
import reascer.wom.gameasset.WOMAnimations;
import reascer.wom.gameasset.WOMSkills;
import reascer.wom.world.item.WOMItems;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.skill.SkillBuilder;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.skill.passive.PassiveSkill;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.EntityDecorations;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.entity.eventlistener.AnimationBeginEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener.EventType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class DevilsContractSkill extends PassiveSkill {
    private static final UUID EVENT_UUID = UUID.fromString("6e1b7c2a-3f4d-4b8e-9a61-d2c5f0e8a417");
    private static final UUID HEALTH_UUID = UUID.fromString("a83f51c4-7d2e-4c09-b6f1-5e9d2a0c7b38");
    private static final Map<Player, List<WitherHit>> PENDING = new WeakHashMap<>();
    private static final Vector4f OVERLAY_COLOR = new Vector4f(0.02F, 0.0F, 0.03F, 0.7F);
    private static final int ALLY_CHECK_INTERVAL = 10;
    private static final double ALLY_CHECK_RANGE = 32.0D;

    private float healthPenalty = 0.5F;
    private float witherConversion = 0.2F;
    private float weaponWitherConversion = 0.4F;
    private int witherOnHitTicks = 60;
    private float witherHealMultiplier = 0.5F;
    private float effectDurationMultiplier = 0.5F;
    private float evilPunishmentCharge = 0.3F;
    private float demonicAscensionCharge = 0.10F;
    private float deathHarvestMultiplier = 0.4F;
    private double shadowStepRadius = 3.0D;
    private int shadowStepWitherTicks = 100;

    private record WitherHit(LivingEntity target, float damage) {}

    public DevilsContractSkill(SkillBuilder<? extends PassiveSkill> builder) {
        super(builder);
    }

    @Override
    public void setParams(CompoundTag tag) {
        super.setParams(tag);
        this.healthPenalty = read(tag, "health_penalty", 0.5F);
        this.witherConversion = read(tag, "wither_conversion", 0.2F);
        this.weaponWitherConversion = read(tag, "weapon_wither_conversion", 0.4F);
        this.witherOnHitTicks = (int) read(tag, "wither_on_hit_ticks", 60.0F);
        this.witherHealMultiplier = read(tag, "wither_heal_multiplier", 0.5F);
        this.effectDurationMultiplier = read(tag, "effect_duration_multiplier", 0.5F);
        this.evilPunishmentCharge = read(tag, "evil_punishment_charge_bonus", 0.3F);
        this.demonicAscensionCharge = read(tag, "demonic_ascension_charge_bonus", 0.10F);
        this.deathHarvestMultiplier = read(tag, "death_harvest_multiplier", 0.4F);
        this.shadowStepRadius = read(tag, "shadow_step_radius", 3.0F);
        this.shadowStepWitherTicks = (int) read(tag, "shadow_step_wither_ticks", 100.0F);
    }

    private static float read(CompoundTag tag, String key, float fallback) {
        return tag.contains(key) ? tag.getFloat(key) : fallback;
    }

    public static boolean isBound(LivingEntity entity) {
        if (!(entity instanceof Player player) || WOMPSkills.DEVILS_CONTRACT == null) return false;
        PlayerPatch<?> patch = EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class);
        return patch != null && patch.getSkill(WOMPSkills.DEVILS_CONTRACT) != null;
    }

    public static DevilsContractSkill get() {
        return WOMPSkills.DEVILS_CONTRACT instanceof DevilsContractSkill skill ? skill : null;
    }

    public float getWitherHealMultiplier() {
        return this.witherHealMultiplier;
    }

    public float getEffectDurationMultiplier() {
        return this.effectDurationMultiplier;
    }

    public float getDeathHarvestMultiplier() {
        return this.deathHarvestMultiplier;
    }

    public float conversionFor(Player player) {
        Item item = player.getMainHandItem().getItem();
        return item == WOMItems.EVIL_TACHI.get() || item == WOMItems.ANTITHEUS.get()
                ? this.weaponWitherConversion : this.witherConversion;
    }

    public void queueWitherHit(Player player, LivingEntity target, float damage) {
        PENDING.computeIfAbsent(player, key -> new ArrayList<>()).add(new WitherHit(target, damage));
    }

    @Override
    public void onInitiate(SkillContainer container) {
        super.onInitiate(container);
        PlayerPatch<?> patch = container.getExecutor();
        Player player = patch.getOriginal();

        AttributeInstance health = player.getAttribute(Attributes.MAX_HEALTH);
        if (health != null && !player.level().isClientSide) {
            health.removeModifier(HEALTH_UUID);
            health.addTransientModifier(new AttributeModifier(HEALTH_UUID, "Devil's Contract",
                    -this.healthPenalty, AttributeModifier.Operation.MULTIPLY_TOTAL));
            if (player.getHealth() > player.getMaxHealth()) player.setHealth(player.getMaxHealth());
        }

        patch.getEventListener().addEventListener(EventType.ANIMATION_BEGIN_EVENT, EVENT_UUID,
                event -> this.onAnimationBegin(container, event));
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void onInitiateClient(SkillContainer container) {
        super.onInitiateClient(container);
        PlayerPatch<?> patch = container.getExecutor();
        patch.getEntityDecorations().addDecorationOverlay(WOMPSkills.DEVILS_CONTRACT.getRegistryName(),
                new EntityDecorations.DecorationOverlay() {
                    @Override
                    public Vector4f color(float partialTick) {
                        return OVERLAY_COLOR;
                    }

                    @Override
                    public boolean shouldRemove() {
                        return patch.getSkill(WOMPSkills.DEVILS_CONTRACT) == null;
                    }
                });
        patch.getEntityDecorations().addParticleGenerator(WOMPSkills.DEVILS_CONTRACT.getRegistryName(),
                new DevilsContractAura(patch));
    }

    @Override
    public void onRemoved(SkillContainer container) {
        super.onRemoved(container);
        PlayerPatch<?> patch = container.getExecutor();
        Player player = patch.getOriginal();
        patch.getEventListener().removeListener(EventType.ANIMATION_BEGIN_EVENT, EVENT_UUID);

        AttributeInstance health = player.getAttribute(Attributes.MAX_HEALTH);
        if (health != null) health.removeModifier(HEALTH_UUID);

        MobEffectInstance wither = player.getEffect(MobEffects.WITHER);
        if (wither != null && wither.isInfiniteDuration()) player.removeEffect(MobEffects.WITHER);
        PENDING.remove(player);
    }

    @Override
    public void updateContainer(SkillContainer container) {
        super.updateContainer(container);
        if (!(container.getExecutor().getOriginal() instanceof ServerPlayer player)) return;

        if (!player.hasEffect(MobEffects.WITHER)) {
            player.addEffect(new MobEffectInstance(MobEffects.WITHER, MobEffectInstance.INFINITE_DURATION, 0, false, false, true));
        }

        if (player.tickCount % ALLY_CHECK_INTERVAL == 0) calmAllies(player);

        List<WitherHit> hits = PENDING.remove(player);
        if (hits == null) return;
        for (WitherHit hit : hits) this.applyWither(player, hit.target(), hit.damage(), this.witherOnHitTicks);
    }

    private void applyWither(ServerPlayer player, LivingEntity target, float damage, int effectTicks) {
        if (!target.isAlive()) return;

        if (damage > 0.0F) {
            int invulnerable = target.invulnerableTime;
            target.invulnerableTime = 0;
            target.setLastHurtByPlayer(player);
            target.hurt(target.damageSources().wither(), damage);
            target.invulnerableTime = invulnerable;
        }
        if (target.isAlive()) target.addEffect(new MobEffectInstance(MobEffects.WITHER, effectTicks, 0), player);
    }

    public void chargeInnate(Player player, float originalDamage, float convertedDamage) {
        PlayerPatch<?> patch = EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class);
        if (patch == null) return;

        SkillContainer innate = patch.getSkill(SkillSlots.WEAPON_INNATE);
        if (innate == null || innate.isEmpty() || innate.isFull() || innate.isActivated()) return;

        float bonus = 0.0F;
        if (innate.hasSkill(WOMPSkills.EVIL_PUNISHMENT)) bonus = this.evilPunishmentCharge;
        else if (innate.hasSkill(WOMSkills.DEMONIC_ASCENSION)) bonus = this.demonicAscensionCharge;

        float amount = convertedDamage + originalDamage * bonus;
        if (amount > 0.0F) innate.getSkill().setConsumptionSynchronize(innate, innate.getResource() + amount);
    }

    public static boolean isAlly(Mob mob) {
        return mob.getType() == EntityType.WITHER_SKELETON || mob.getType().is(DevilsContractEvents.ALLIES);
    }

    private static void calmAllies(ServerPlayer player) {
        for (Mob mob : player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(ALLY_CHECK_RANGE),
                mob -> mob.getTarget() == player && isAlly(mob) && mob.getLastHurtByMob() != player
                        && !mob.getType().is(Tags.EntityTypes.BOSSES))) {
            mob.setTarget(null);
            mob.getNavigation().stop();
        }
    }

    private boolean isShadowStep(AnimationBeginEvent event) {
        for (AnimationAccessor<?> accessor : List.of(WOMAnimations.SHADOWSTEP_FORWARD, WOMAnimations.SHADOWSTEP_BACKWARD,
                WOMAnimations.SHADOWSTEP_LEFT, WOMAnimations.SHADOWSTEP_RIGHT)) {
            if (accessor != null && accessor.get() == event.getAnimation()) return true;
        }
        return false;
    }

    private void onAnimationBegin(SkillContainer container, AnimationBeginEvent event) {
        if (!(container.getExecutor().getOriginal() instanceof ServerPlayer player) || !this.isShadowStep(event)) return;

        for (LivingEntity target : player.level().getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(this.shadowStepRadius),
                target -> target != player && target.isAlive() && !player.isAlliedTo(target)
                        && target.distanceToSqr(player) <= this.shadowStepRadius * this.shadowStepRadius)) {
            target.addEffect(new MobEffectInstance(MobEffects.WITHER, this.shadowStepWitherTicks, 0), player);
        }
    }
}