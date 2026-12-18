package net.womp.skill.identity.devils_contract;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.womp.WOMPlus;
import yesman.epicfight.registry.entries.EpicFightSkills;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.entity.DeathHarvestOrb;

import java.util.Map;

@EventBusSubscriber(modid = WOMPlus.MODID)
public final class DevilsContractEvents {
    public static final TagKey<EntityType<?>> ALLIES =
            TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(WOMPlus.MODID, "devils_contract_allies"));

    private static final Map<Holder<MobEffect>, Holder<MobEffect>> INVERTED = Map.of(
            MobEffects.MOVEMENT_SPEED, MobEffects.MOVEMENT_SLOWDOWN,
            MobEffects.MOVEMENT_SLOWDOWN, MobEffects.MOVEMENT_SPEED,
            MobEffects.DAMAGE_BOOST, MobEffects.WEAKNESS,
            MobEffects.WEAKNESS, MobEffects.DAMAGE_BOOST,
            MobEffects.DIG_SPEED, MobEffects.DIG_SLOWDOWN,
            MobEffects.DIG_SLOWDOWN, MobEffects.DIG_SPEED,
            MobEffects.NIGHT_VISION, MobEffects.BLINDNESS,
            MobEffects.BLINDNESS, MobEffects.NIGHT_VISION,
            MobEffects.LUCK, MobEffects.UNLUCK,
            MobEffects.UNLUCK, MobEffects.LUCK);

    private static boolean inverting;

    private DevilsContractEvents() {}

    @SubscribeEvent
    public static void onEffectApplicable(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();
        if (inverting || entity.level().isClientSide || !DevilsContractSkill.isBound(entity)) return;

        MobEffectInstance instance = event.getEffectInstance();
        Holder<MobEffect> effect = instance.getEffect();
        if (effect.is(MobEffects.POISON)) {
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            return;
        }

        Holder<MobEffect> inverted = INVERTED.entrySet().stream()
                .filter(entry -> effect.is(entry.getKey()))
                .map(Map.Entry::getValue)
                .findFirst().orElse(null);
        DevilsContractSkill skill = DevilsContractSkill.get();
        if (inverted == null || skill == null) return;

        event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        int duration = instance.isInfiniteDuration() ? MobEffectInstance.INFINITE_DURATION
                : Math.max(1, (int) (instance.getDuration() * skill.getEffectDurationMultiplier()));
        inverting = true;
        try {
            entity.addEffect(new MobEffectInstance(inverted, duration, instance.getAmplifier(),
                    instance.isAmbient(), instance.isVisible(), instance.showIcon()));
        } finally {
            inverting = false;
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onAttacked(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        DamageSource source = event.getSource();
        if (entity.level().isClientSide || !source.is(DamageTypes.WITHER) || source.getEntity() != null) return;
        if (!DevilsContractSkill.isBound(entity)) return;

        DevilsContractSkill skill = DevilsContractSkill.get();
        event.setCanceled(true);
        if (skill != null) entity.heal(event.getAmount() * skill.getWitherHealMultiplier());
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onHurt(LivingIncomingDamageEvent event) {
        LivingEntity target = event.getEntity();
        DamageSource source = event.getSource();
        if (target.level().isClientSide || source.is(DamageTypes.WITHER)) return;
        if (!(source.getEntity() instanceof Player player) || source.getDirectEntity() != player || target == player) return;
        if (!DevilsContractSkill.isBound(player)) return;

        DevilsContractSkill skill = DevilsContractSkill.get();
        if (skill == null) return;

        float original = event.getAmount();
        float wither = original * skill.conversionFor(player);
        event.setAmount(original - wither);
        skill.queueWitherHit(player, target, wither);

        if (source instanceof EpicFightDamageSource epicFightSource && epicFightSource.shouldChargeWeapon()) {
            skill.chargeInnate(player, original, wither);
        }
    }

    @SubscribeEvent
    public static void onChangeTarget(LivingChangeTargetEvent event) {
        if (!(event.getEntity() instanceof Mob mob) || !(event.getNewAboutToBeSetTarget() instanceof Player player)) return;
        if (!DevilsContractSkill.isAlly(mob) || mob.getType().is(Tags.EntityTypes.BOSSES)) return;
        if (mob.getLastHurtByMob() == player || !DevilsContractSkill.isBound(player)) return;
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        DamageSource source = event.getSource();
        if (source.is(EpicFightDamageTypeTags.WEAPON_INNATE)) return;

        Entity cause = source.getEntity();
        if (cause == null && source.is(DamageTypes.WITHER)) cause = event.getEntity().getKillCredit();
        if (!(cause instanceof ServerPlayer player) || !DevilsContractSkill.isBound(player)) return;

        PlayerPatch<?> patch = EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class);
        DevilsContractSkill skill = DevilsContractSkill.get();
        if (patch == null || skill == null || patch.getSkill(EpicFightSkills.DEATH_HARVEST.get()) == null) return;

        int value = (int) (player.getAttributeValue(Attributes.ATTACK_DAMAGE) * skill.getDeathHarvestMultiplier());
        if (value <= 0) return;
        LivingEntity dead = event.getEntity();
        player.level().addFreshEntity(new DeathHarvestOrb(player, dead.getX(), dead.getY(0.5D), dead.getZ(), value));
    }
}
