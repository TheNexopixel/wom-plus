package net.womp.gameasset.animation;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.ModList;
import net.womp.api.animation.AnimUtils;
import net.womp.api.animation.JointTrack;
import net.womp.api.animation.WingParticles;
import net.womp.effect.WOMPEffects;
import net.womp.gameasset.WOMPSounds;
import org.joml.Vector3f;
import reascer.wom.animation.WomAnimationProperty;
import reascer.wom.animation.attacks.BasicMultipleAttackAnimation;
import reascer.wom.gameasset.colliders.WOMWeaponColliders;
import reascer.wom.particle.WOMParticles;
import reascer.wom.world.damagesources.WOMDamageType;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.*;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.effect.EpicFightMobEffects;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static net.womp.api.animation.JointTrack.getJointWithTranslation;


public class WOMPAnimations {

    // BLACKSTAR
    public static AnimationManager.AnimationAccessor<StaticAnimation> BLACKSTAR_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> BLACKSTAR_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BLACKSTAR_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BLACKSTAR_DFB_WINDUP;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> BLACKSTAR_DFB_RELEASE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> BLACKSTAR_COUNTERATTACK;

    // EVIL TACHI

    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_IDLE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_RUN;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_JUMP;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_KNEEL;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_SNEAK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_ODACHI_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> EVIL_ODACHI_PARRY1;
    public static AnimationManager.AnimationAccessor<GuardAnimation> EVIL_ODACHI_PARRY2;
    public static AnimationManager.AnimationAccessor<GuardAnimation> EVIL_ODACHI_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<ActionAnimation> EVIL_ODACHI_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_AUTO4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_AUTO5;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> EVIL_ODACHI_AIRSLASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_BEAAAMMMM;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_COUNTER;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_BATTOJUTSO;
    public static AnimationManager.AnimationAccessor<ActionAnimation> EVIL_ODACHI_OVERHEADSLASH_CHARGE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_OVERHEADSLASH_RELEASE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_ODACHI_BURST;


    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_TACHI_NEW_IDLE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO4;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> EVIL_TACHI_NEW_AIRSLASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_DASH;

    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO1_SKILL;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO1_SKILL_B;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO2_SKILL;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO3_SKILL;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AUTO4_SKILL;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_BATTOJUTSO;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_BATTOJUTSO_SKILL;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVIL_TACHI_NEW_DFB_WINDUP;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_DFB_RELEASE;

    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AIRSLASH_SKILL;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_AIRSLASH_SKILL2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> EVIL_TACHI_NEW_DASH_SKILL;

 // GREATAXE
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_ONEHAND_IDLE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_ONEHAND_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_ONEHAND_RUN;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_ONEHAND_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> GREATAXE_ONEHAND_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_AUTO4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_DASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_AIRSLASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_AIRSLASH_NEW;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_ONEHAND_GUARD_COUNTER;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> COMET;

    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_DUAL_IDLE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_DUAL_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_DUAL_RUN;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_AUTO4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> GREATAXE_AIRSLASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> ANNIHILATE;

    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATAXE_DUAL_REIFT_IDLE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_REIFT_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_REIFT_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_REIFT_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_REIFT_AUTO4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> GREATAXE_DUAL_REIFT_DASH;

    // HOLLOW

    public static AnimationManager.AnimationAccessor<StaticAnimation> HOLLOW_GUARD_STANCE_IDLE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> HOLLOW_OCHS_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> HOLLOW_OCHS_RUN;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_AUTO4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_AUTO5;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_AIRSLASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_DASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_GUARD_STANCE_COUNTER;

    public static AnimationManager.AnimationAccessor<StaticAnimation> HOLLOW_ONEHANDED_IDLE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> HOLLOW_ONEHANDED_WALK;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_ONEHANDED_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_ONEHANDED_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> HOLLOW_ONEHANDED_AUTO3;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> RAAAHHHHH;


    // NOVA

    public static AnimationManager.AnimationAccessor<StaticAnimation> NOVA_ONEHAND_IDLE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_AUTO4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_DASH;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_AIRSLASH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> NOVA_ONEHAND_DFB_WINDUP;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> NOVA_ONEHAND_DFB_RELEASE;
    public static AnimationManager.AnimationAccessor<ActionAnimation> NOVA_ASTRAL_ACCELERATION;

    public static void build(AnimationManager.AnimationBuilder builder) {
        Armatures.ArmatureAccessor<HumanoidArmature> biped = Armatures.BIPED;

        NOVA_ONEHAND_IDLE = builder.nextAccessor("biped/living/nova_onehand_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));


        NOVA_ONEHAND_AUTO1 = builder.nextAccessor("biped/combat/nova_onehand_auto1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.46f, 0.7F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.2f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.4F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        NOVA_ONEHAND_AUTO2 = builder.nextAccessor("biped/combat/nova_onehand_auto2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.46f, 0.7F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.2F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        NOVA_ONEHAND_AUTO3 = builder.nextAccessor("biped/combat/nova_onehand_auto3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.46f, 0.7F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.2F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        NOVA_ONEHAND_AUTO4 = builder.nextAccessor("biped/combat/nova_onehand_auto4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.4f, 0.56f, 0.7F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.352f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.2F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        NOVA_ONEHAND_DASH = builder.nextAccessor("biped/combat/nova_onehand_dash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.4f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.152f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.2F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        NOVA_ONEHAND_AIRSLASH = builder.nextAccessor("biped/combat/nova_onehand_airslash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.25f, 0.43f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.452f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.4F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        NOVA_ONEHAND_DFB_WINDUP = builder.nextAccessor("biped/skill/nova_onehand_dfb_windup", ac ->
                new StaticAnimation(1.2F, false, ac, biped)
                        .newConditionalTimePair((entitypatch) -> entitypatch.getOriginal().isUsingItem() ? 0 : 1, 0.0F, Float.MAX_VALUE)
                        .addConditionalState(0, EntityState.UPDATE_LIVING_MOTION, false)
                        .addConditionalState(1, EntityState.UPDATE_LIVING_MOTION, true)
                        .newTimePair(0.0F, Float.MAX_VALUE).addStateRemoveOld(EntityState.CAN_SWITCH_HAND_ITEM, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false)
        );

        NOVA_ONEHAND_DFB_RELEASE = builder.nextAccessor("biped/skill/nova_onehand_dfb_release", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.05F, 0.05F, 0.3F, 0.50F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE,WOMDamageType.BLACKOUT))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false));

        NOVA_ASTRAL_ACCELERATION = builder.nextAccessor("biped/skill/astral_acceleration", ac ->
                new ActionAnimation(0.12F, ac, biped)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.93f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.WHOOSH_SHARP.get(),
                                                        SoundSource.PLAYERS,
                                                        1.8F,
                                                        1.8F
                                                )

                                        , AnimationEvent.Side.SERVER),
                                AnimationEvent.InTimeEvent.create(0.45f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.WHOOSH_BIG.get(),
                                                        SoundSource.PLAYERS,
                                                        1.2F,
                                                        1.1F
                                                )

                                        , AnimationEvent.Side.SERVER),
                                AnimationEvent.InTimeEvent.create(
                                        0.9f,

                                        (e, s, p) -> {

                                            LivingEntity entity = e.getOriginal();

                                            ItemStack weapon = entity.getMainHandItem();

                                            int sweepingLevel = EnchantmentHelper.getTagEnchantmentLevel(
                                                    Enchantments.SWEEPING_EDGE,
                                                    weapon
                                            );

                                            int amplifier = 0 + sweepingLevel;

                                            entity.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.DIG_SPEED,
                                                            400,
                                                            amplifier,
                                                            false,
                                                            false,
                                                            true
                                                    )
                                            );
                                        },

                                        AnimationEvent.Side.SERVER
                                ),
                                AnimationEvent.InTimeEvent.create(
                                        0.9f,

                                        (e, s, p) -> {

                                            LivingEntity entity = e.getOriginal();

                                            ItemStack weapon = entity.getMainHandItem();

                                            int sweepingLevel = EnchantmentHelper.getTagEnchantmentLevel(
                                                    Enchantments.SWEEPING_EDGE,
                                                    weapon

                                            );
                                            if  (sweepingLevel == 0) {
                                                return;
                                            }


                                            entity.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.MOVEMENT_SPEED,
                                                            300,
                                                            sweepingLevel,
                                                            false,
                                                            false,
                                                            true
                                                    )
                                            );
                                        },

                                        AnimationEvent.Side.SERVER
                                ),
                                AnimationEvent.InTimeEvent.create(
                                        0.9f,

                                        (e, s, p) -> {

                                            LivingEntity entity = e.getOriginal();

                                            entity.addEffect(
                                                    new MobEffectInstance(
                                                            MobEffects.REGENERATION,
                                                            350, 0, false, false, true
                                                    )
                                            );
                                        }, AnimationEvent.Side.SERVER
                                )
                        )
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.85f,
                                        (e, s, p) -> {

                                            LivingEntity entity = e.getOriginal();

                                            double radius = 1.5D;

                                            int particleCount = 80;

                                            DustParticleOptions yellowDust =
                                                    new DustParticleOptions(
                                                            new Vector3f(1.0F, 1.0F, 0.0F),
                                                            1.0F
                                                    );

                                            for (int i = 0; i < particleCount; i++) {

                                                double angle =
                                                        (Math.PI * 2.0D / particleCount) * i;

                                                double x =
                                                        entity.getX() + Math.cos(angle) * radius;

                                                double z =
                                                        entity.getZ() + Math.sin(angle) * radius;

                                                double y = entity.getY() + 0.05D;

                                                entity.level().addParticle(
                                                        yellowDust,

                                                        x,
                                                        y,
                                                        z,

                                                        0.0D,
                                                        0.0D,
                                                        0.0D
                                                );
                                            }
                                        },
                                        AnimationEvent.Side.CLIENT
                                ),
                                AnimationEvent.InTimeEvent.create(
                                        1.05f,
                                        (e, s, p) -> {

                                            LivingEntity entity = e.getOriginal();

                                            double radius = 2.5D;

                                            int particleCount = 80;

                                            DustParticleOptions yellowDust =
                                                    new DustParticleOptions(
                                                            new Vector3f(1.0F, 1.0F, 0.0F),
                                                            1.0F
                                                    );

                                            for (int i = 0; i < particleCount; i++) {

                                                double angle =
                                                        (Math.PI * 2.0D / particleCount) * i;

                                                double x =
                                                        entity.getX() + Math.cos(angle) * radius;

                                                double z =
                                                        entity.getZ() + Math.sin(angle) * radius;

                                                double y = entity.getY() + 0.05D;

                                                entity.level().addParticle(
                                                        yellowDust,

                                                        x,
                                                        y,
                                                        z,

                                                        0.0D,
                                                        0.0D,
                                                        0.0D
                                                );
                                            }
                                        },
                                        AnimationEvent.Side.CLIENT
                                )
                        )
        );

        BLACKSTAR_GUARD = builder.nextAccessor("biped/living/blackstar_guard", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        BLACKSTAR_GUARD_HIT = builder.nextAccessor("biped/living/blackstar_guard_hit", ac ->
                new GuardAnimation(0.12F, ac, biped));

        BLACKSTAR_NEUTRALIZED = builder.nextAccessor("biped/living/blackstar_neutralized", ac ->
                new LongHitAnimation(0.12F, ac, biped));

        BLACKSTAR_DFB_WINDUP = builder.nextAccessor("biped/skill/blackstar_dfb_windup", ac ->
                new StaticAnimation(1.2F, false, ac, biped)
                        .newConditionalTimePair((entitypatch) -> entitypatch.getOriginal().isUsingItem() ? 0 : 1, 0.0F, Float.MAX_VALUE)
                        .addConditionalState(0, EntityState.UPDATE_LIVING_MOTION, false)
                        .addConditionalState(1, EntityState.UPDATE_LIVING_MOTION, true)
                        .newTimePair(0.0F, Float.MAX_VALUE).addStateRemoveOld(EntityState.CAN_SWITCH_HAND_ITEM, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false)
        );

        BLACKSTAR_DFB_RELEASE = builder.nextAccessor("biped/skill/blackstar_dfb_release", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.05F, 0.2F, 0.4F, 0.50F, WOMWeaponColliders.BLACKSTAR_HEAD, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE,WOMDamageType.BLACKOUT))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false));

        BLACKSTAR_COUNTERATTACK = builder.nextAccessor("biped/skill/blackstar_counterattack", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.42f, 0.6f, 0.7F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.4F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE,EpicFightParticles.AIR_BURST)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_IDLE = builder.nextAccessor("biped/living/greataxe_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_DUAL_REIFT_IDLE = builder.nextAccessor("biped/living/greataxe_dual_reift_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_DUAL_WALK = builder.nextAccessor("biped/living/greataxe_walk", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_DUAL_RUN = builder.nextAccessor("biped/living/greataxe_run", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_ONEHAND_IDLE = builder.nextAccessor("biped/living/greataxe_onehand_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_ONEHAND_WALK = builder.nextAccessor("biped/living/greataxe_onehand_walk", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_ONEHAND_RUN = builder.nextAccessor("biped/living/greataxe_onehand_run", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_ONEHAND_GUARD = builder.nextAccessor("biped/living/greataxe_onehand_guard", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        GREATAXE_ONEHAND_GUARD_HIT = builder.nextAccessor("biped/living/greataxe_onehand_guard_hit", ac ->
                new GuardAnimation(0.12F, ac, biped));

        GREATAXE_ONEHAND_AUTO1 = builder.nextAccessor("biped/combat/greataxe_onehand_auto1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.35f, 0.54f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_AUTO2 = builder.nextAccessor("biped/combat/greataxe_onehand_auto2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.43f, 0.64f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_AUTO3 = builder.nextAccessor("biped/combat/greataxe_onehand_auto3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.46f, 0.65f, 0.9F, WOMPCollider.GREATAXE_BIG, biped.get().rootJoint, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.55F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(0.0F, -0.25F, -1.0F), Armatures.BIPED.get().toolR, 1.1D, 1.5F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_AUTO4 = builder.nextAccessor("biped/combat/greataxe_onehand_auto4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.66f, 0.8f, 0.9F, WOMPCollider.GREATAXE_BIG, biped.get().rootJoint, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(4.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.8F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(0.0F, -0.25F, -2.0F), Armatures.BIPED.get().toolR, 2.0D, 2.0F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_AIRSLASH = builder.nextAccessor("biped/combat/greataxe_onehand_airslash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.26f, 0.44f, 0.8F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.3f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_AIRSLASH_NEW = builder.nextAccessor("biped/combat/greataxe_onehand_airslash_new", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.48f, 0.8F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5.3f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.45F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(0.0F, -0.25F, -2.0F), Armatures.BIPED.get().toolR, 1.1D, 1.5F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_DASH = builder.nextAccessor("biped/combat/greataxe_onehand_dash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.42f, 0.54f, 0.8F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.5f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD)
                        .addProperty(AnimUtils.LAUNCH, new AnimUtils.Launch(0.8D, 30, 2.0F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND,SoundEvents.EMPTY)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addEvents(

                                // SFX
                                AnimationEvent.InTimeEvent.create(0.42f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.WHOOSH_SHARP.get(),
                                                        SoundSource.PLAYERS,
                                                        0.9F,
                                                        0.9F
                                                )

                                        , AnimationEvent.Side.SERVER))

                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_ONEHAND_GUARD_COUNTER = builder.nextAccessor("biped/skill/greataxe_onehand_counter", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.20f, 0.4f, 0.6f, 1.2f, 0.7f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.7F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9F))
                        ,

                        new AttackAnimation.Phase(0.7f, 0.7f, 0.70f, 0.9f, 1.23f, 3.51f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.7F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        COMET = builder.nextAccessor("biped/skill/comet", (accessor) ->

                new BasicMultipleAttackAnimation(0.12F, accessor, biped,

                        new AttackAnimation.Phase(0.0f, 0.55f, 0.55f, 0.6f, 2.2f, 0.6f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND,EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,

                        new AttackAnimation.Phase(0.6f, 0.65f, 0.65f, 0.7f, 2.2f, 0.7f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND,SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(0.7f, 0.20f, 0.75f, 0.8f, 2.2f, 0.8f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(0.8f, 0.20f, 0.85f, 0.9f, 2.2f, 0.9f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(0.9f, 0.20f, 0.95f, 1.0f, 2.2f, 1.0f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(1.0f, 0.20f, 1.05f, 1.1f, 2.2f, 1.1f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(1.1f, 0.20f, 1.1f, 1.15f, 2.2f, 1.15f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(1.15f, 0.20f, 1.15f, 1.2f, 2.2f, 1.2f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,
                        new AttackAnimation.Phase(1.2f, 0.20f, 1.2f, 1.25f, 2.2f, 1.25f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5F))
                        ,

                        new AttackAnimation.Phase(1.25f, 0.7f, 1.25f, 1.3f, 2.53f, 5.51f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(2.7F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL,true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.NO_GRAVITY_TIME,TimePairList.create(0.4F,1.25F))
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        1.25F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(1.0F, -0.25F, -2.0F), Armatures.BIPED.get().rootJoint, 3.0D, 4.0F))
                        .addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create(
                                (e, s, p) ->
                                        e.getOriginal().addEffect(new MobEffectInstance(EpicFightMobEffects.STUN_IMMUNITY.get(), 25, 60 )), AnimationEvent.Side.SERVER
                        ))
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(
                                        0.5F,
                                        1.2F,
                                        (e, s, p) -> {

                                            var entity = e.getOriginal();
                                            if (entity == null) {
                                                return;
                                            }

                                            RandomSource random = RandomSource.create();

                                            Vec3 basePos = JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(0F, -1.0F, -0.2F),
                                                    Armatures.BIPED.get().rootJoint
                                            );

                                            List<Vec3> positions = new ArrayList<>();

                                            positions.add(JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(-0.25F, 0F, 0F),
                                                    Armatures.BIPED.get().legL));

                                            positions.add(JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(0.25F, 0F, 0F),
                                                    Armatures.BIPED.get().legR));

                                            positions.add(JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(0F, -0.2F, -0.2F),
                                                    Armatures.BIPED.get().rootJoint));

                                            for (Vec3 pos : positions) {

                                                if (pos == null)
                                                    continue;

                                                double x = (random.nextDouble() - 0.5D) * 0.45D;
                                                double y = random.nextDouble() * 0.15D;
                                                double z = (random.nextDouble() - 0.5D) * 0.45D;

                                                Particle smoke = Minecraft.getInstance().particleEngine.createParticle(
                                                        ParticleTypes.POOF,
                                                        pos.x + x,
                                                        pos.y + y,
                                                        pos.z + z,
                                                        entity.getDeltaMovement().x * 0.2,
                                                        0.08,
                                                        entity.getDeltaMovement().z * 0.2
                                                );

                                                if (smoke != null) {
                                                    smoke.scale(0.4F);
                                                    smoke.setLifetime(25);
                                                }
                                            }

                                            if (basePos != null) {

                                                for (int i = 0; i < 8; i++) {

                                                    double x = (random.nextDouble() - 0.5D) * 0.8D;
                                                    double z = (random.nextDouble() - 0.5D) * 0.8D;

                                                    Particle smoke = Minecraft.getInstance().particleEngine.createParticle(
                                                            ParticleTypes.POOF,
                                                            basePos.x + x,
                                                            basePos.y,
                                                            basePos.z + z,
                                                            x * 0.05,
                                                            0.12,
                                                            z * 0.05
                                                    );

                                                    if (smoke != null) {
                                                        smoke.scale(0.3F);
                                                        smoke.setLifetime(22);
                                                    }
                                                }
                                            }

                                            entity.level().addParticle(
                                                    ParticleTypes.CLOUD,
                                                    entity.getX(),
                                                    entity.getY() + 0.1,
                                                    entity.getZ(),
                                                    0,
                                                    0.15,
                                                    0
                                            );

                                        },
                                        AnimationEvent.Side.CLIENT
                                ),
                                AnimationEvent.InTimeEvent.create(
                                        0.45F,
                                        (e, s, p) -> {

                                            var entity = e.getOriginal();
                                            RandomSource random = RandomSource.create();

                                            for (int i = 0; i < 28; i++) {

                                                double angle = Math.PI * 2.0 * i / 28.0;

                                                double radius = 0.2 + random.nextDouble() * 0.2;

                                                double x = Math.cos(angle) * radius;
                                                double z = Math.sin(angle) * radius;

                                                double speed = 0.9 + random.nextDouble() * 1.1;

                                                entity.level().addParticle(
                                                        ParticleTypes.CLOUD,
                                                        entity.getX() + x,
                                                        entity.getY() + 0.05,
                                                        entity.getZ() + z,
                                                        x * speed,
                                                        0.05,
                                                        z * speed
                                                );
                                            }

                                        },
                                        AnimationEvent.Side.CLIENT
                                )

                        )
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.45f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.FIREWORK_ROCKET_BLAST,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.65F
                                                )


                                        , AnimationEvent.Side.SERVER))
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.49f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.ENDER_DRAGON_SHOOT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.8F
                                                )


                                        , AnimationEvent.Side.SERVER))

                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false));

        GREATAXE_DUAL_AUTO1 = builder.nextAccessor("biped/combat/greataxe_dual_auto1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.20f, 0.4f, 0.6f, 1.2f, 0.7f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9F))
                        ,

                        new AttackAnimation.Phase(0.8f, 0.9f, 1.00f, 1.3f, 1.23f, 3.51f, InteractionHand.OFF_HAND, biped.get().toolL, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.80F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_AUTO2 = builder.nextAccessor("biped/combat/greataxe_dual_auto2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.20f, 0.35f, 0.5f, 1.7f, 0.55f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.85F))
                        ,

                        new AttackAnimation.Phase(0.6f, 0.6f, 0.80f, 1.0f, 1.73f, 1.05f, InteractionHand.OFF_HAND, biped.get().toolL, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.8F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(0F))
                        ,
                        new AttackAnimation.Phase(1.1f, 1.2f, 1.35f, 1.55f, 1.73f, 3.51f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.92F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        1.45F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(1.0F, -0.25F, -2.0F), Armatures.BIPED.get().rootJoint,0.5D, 1.0F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_AUTO3 = builder.nextAccessor("biped/combat/greataxe_dual_auto3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.50f, 0.67f, 0.72f, 1.1f, 0.73f, InteractionHand.OFF_HAND, biped.get().toolL, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,

                        new AttackAnimation.Phase(0.74f, 0.75f, 0.76f, 0.85f, 1.13f, 0.86f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F)),

                        new AttackAnimation.Phase(0.87f, 0.87f, 0.88f, 1.03f, 1.23f, 3.51f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(6F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.75F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-0.0F, 0.25F, -4.0F), Armatures.BIPED.get().rootJoint, 2.0D, 2.0F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_AUTO4 = builder.nextAccessor("biped/combat/greataxe_dual_auto4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.71F, 0.91F, 1.13F, 1.87F, WOMPCollider.GREATAXE_BIG, biped.get().rootJoint, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.1F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(6F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.95F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-0.0F, 0.0F, -3.0F), Armatures.BIPED.get().rootJoint, 3.0D, 4.0F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_DASH = builder.nextAccessor("biped/combat/greataxe_dual_dash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.50f, 0.47f, 0.52f, 1.3f, 0.53f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.8F))
                        ,

                        new AttackAnimation.Phase(0.54f, 0.55f, 0.56f, 0.75f, 1.3f, 2.86f, InteractionHand.OFF_HAND, biped.get().toolL, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.7F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_AIRSLASH = builder.nextAccessor("biped/combat/greataxe_scissors", (accessor) ->
                new AirSlashAnimation(0.12F, 0.65F, 0.7F, 1.27F, WOMPCollider.EVIL_TACHI_BATTOJUTSO, biped.get().rootJoint, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.7F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get())
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0.0F, 0.55F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        ANNIHILATE = builder.nextAccessor("biped/skill/annihilate", (accessor) ->

                new BasicMultipleAttackAnimation(0.12F, accessor, biped,

                        new AttackAnimation.Phase(0.0f, 0.15f, 0.20f, 0.25f, 2.2f, 0.25f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,
                        new AttackAnimation.Phase(0.25f, 0.15f, 0.25f, 0.3f, 2.2f, 0.3f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,


                        new AttackAnimation.Phase(0.3f, 0.15f, 0.30f, 0.35f, 2.2f, 0.35f, InteractionHand.OFF_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,
                        new AttackAnimation.Phase(0.35f, 0.15f, 0.35f, 0.4f, 2.2f, 0.4f, InteractionHand.OFF_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,
                        new AttackAnimation.Phase(0.4f, 0.15f, 0.40f, 0.45f, 2.2f, 0.45f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,
                        new AttackAnimation.Phase(0.45f, 0.15f, 0.45f, 0.5f, 2.2f, 0.5f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,

                        new AttackAnimation.Phase(0.5f, 0.55f, 0.50f, 0.65f, 2.2f, 0.65f, InteractionHand.OFF_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,
                        new AttackAnimation.Phase(0.65f, 0.65f, 0.65f, 0.7f, 2.2f, 0.9f, InteractionHand.OFF_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.2F))
                        ,

                        new AttackAnimation.Phase(0.9f, 0.8f, 0.9f, 1.0f, 2.53f, 5.51f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(2.7F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(8.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL,true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.NO_GRAVITY_TIME,TimePairList.create(0.4F,1.25F))
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.95F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-1.0F, -0.25F, -3.0F), Armatures.BIPED.get().rootJoint, 3.0D, 4.0F))
                        .addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create(
                                (e, s, p) ->
                                        e.getOriginal().addEffect(new MobEffectInstance(EpicFightMobEffects.STUN_IMMUNITY.get(), 35, 60 )), AnimationEvent.Side.SERVER
                        ))
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(
                                        0.12F,
                                        0.8F,
                                        (e, s, p) -> {

                                            var entity = e.getOriginal();
                                            if (entity == null) {
                                                return;
                                            }

                                            RandomSource random = RandomSource.create();

                                            Vec3 basePos = JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(0F, -1.0F, -0.2F),
                                                    Armatures.BIPED.get().rootJoint
                                            );

                                            List<Vec3> positions = new ArrayList<>();

                                            positions.add(JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(-0.25F, 0F, 0F),
                                                    Armatures.BIPED.get().legL));

                                            positions.add(JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(0.25F, 0F, 0F),
                                                    Armatures.BIPED.get().legR));

                                            positions.add(JointTrack.getJointWithTranslation(
                                                    Minecraft.getInstance().player,
                                                    entity,
                                                    new Vec3f(0F, -0.2F, -0.2F),
                                                    Armatures.BIPED.get().rootJoint));

                                            for (Vec3 pos : positions) {

                                                if (pos == null)
                                                    continue;

                                                double x = (random.nextDouble() - 0.5D) * 0.45D;
                                                double y = random.nextDouble() * 0.15D;
                                                double z = (random.nextDouble() - 0.5D) * 0.45D;

                                                Particle smoke = Minecraft.getInstance().particleEngine.createParticle(
                                                        ParticleTypes.POOF,
                                                        pos.x + x,
                                                        pos.y + y,
                                                        pos.z + z,
                                                        entity.getDeltaMovement().x * 0.2,
                                                        0.08,
                                                        entity.getDeltaMovement().z * 0.2
                                                );

                                                if (smoke != null) {
                                                    smoke.scale(0.3F);
                                                    smoke.setLifetime(15);
                                                }
                                            }

                                            if (basePos != null) {

                                                for (int i = 0; i < 8; i++) {

                                                    double x = (random.nextDouble() - 0.5D) * 0.8D;
                                                    double z = (random.nextDouble() - 0.5D) * 0.8D;

                                                    Particle smoke = Minecraft.getInstance().particleEngine.createParticle(
                                                            ParticleTypes.POOF,
                                                            basePos.x + x,
                                                            basePos.y,
                                                            basePos.z + z,
                                                            x * 0.05,
                                                            0.12,
                                                            z * 0.05
                                                    );

                                                    if (smoke != null) {
                                                        smoke.scale(0.2F);
                                                        smoke.setLifetime(12);
                                                    }
                                                }
                                            }

                                            entity.level().addParticle(
                                                    ParticleTypes.CLOUD,
                                                    entity.getX(),
                                                    entity.getY() + 0.1,
                                                    entity.getZ(),
                                                    0,
                                                    0.15,
                                                    0
                                            );

                                        },
                                        AnimationEvent.Side.CLIENT
                                ),
                                AnimationEvent.InTimeEvent.create(
                                        0.10F,
                                        (e, s, p) -> {

                                            var entity = e.getOriginal();
                                            RandomSource random = RandomSource.create();

                                            for (int i = 0; i < 28; i++) {

                                                double angle = Math.PI * 2.0 * i / 28.0;

                                                double radius = 0.2 + random.nextDouble() * 0.2;

                                                double x = Math.cos(angle) * radius;
                                                double z = Math.sin(angle) * radius;

                                                double speed = 0.9 + random.nextDouble() * 1.1;

                                                entity.level().addParticle(
                                                        ParticleTypes.CLOUD,
                                                        entity.getX() + x,
                                                        entity.getY() + 0.05,
                                                        entity.getZ() + z,
                                                        x * speed,
                                                        0.05,
                                                        z * speed
                                                );
                                            }

                                        },
                                        AnimationEvent.Side.CLIENT
                                )

                        )
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.1f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.FIREWORK_ROCKET_BLAST,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.65F
                                                )


                                        , AnimationEvent.Side.SERVER))
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.14f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.ENDER_DRAGON_SHOOT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.8F
                                                )


                                        , AnimationEvent.Side.SERVER))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false));


        GREATAXE_DUAL_REIFT_AUTO1 = builder.nextAccessor("biped/combat/greataxe_dual_reift_attack1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.20f, 0.3f, 0.5f, 1.2f, 0.7f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9F))
                        ,

                        new AttackAnimation.Phase(0.8f, 0.9f, 1.00f, 1.3f, 1.23f, 3.51f, InteractionHand.OFF_HAND, biped.get().toolL, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.80F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_REIFT_AUTO2 = builder.nextAccessor("biped/combat/greataxe_dual_reift_attack2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.20f, 0.4f, 0.6f, 1.2f, 0.7f, InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9F))
                        ,

                        new AttackAnimation.Phase(0.8f, 0.9f, 1.10f, 1.4f, 1.23f, 3.51f, InteractionHand.MAIN_HAND,
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolR, null),
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolL, null))
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.80F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        1.3F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-1.0F, -0.25F, -2.0F), Armatures.BIPED.get().toolR, 1.4D, 1.4F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        GREATAXE_DUAL_REIFT_AUTO3 = builder.nextAccessor("biped/combat/greataxe_dual_reift_attack3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.5f, 0.45f, 0.6f, 1.23f, 0.6f, InteractionHand.MAIN_HAND,
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolR, null))
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.50F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F)),

        new AttackAnimation.Phase(0.6f, 0.5f, 0.6f, 0.8f, 1.23f, 5.6f, InteractionHand.OFF_HAND,
                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolL, null))
                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.60F))
                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.3F))
                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))

                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.85F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-0.0F, -0.25F, -2.0F), Armatures.BIPED.get().toolL, 1.4D, 1.4F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));


        GREATAXE_DUAL_REIFT_AUTO4 = builder.nextAccessor("biped/combat/greataxe_dual_reift_attack4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.2f, 0.45f, 0.58f, 1.23f, 0.6f, InteractionHand.MAIN_HAND,
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolR, null),
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolL, null))
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.50F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F)),

                        new AttackAnimation.Phase(0.65f, 0.20f, 0.65f, 0.75f, 1.2f, 8.7f, InteractionHand.MAIN_HAND, biped.get().rootJoint, WOMPCollider.GREATAXE_BIG)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(4.9F))

                )

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.7F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-0.0F, 0.0F, -2.0F), Armatures.BIPED.get().rootJoint, 3.0D, 4.0F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));


        GREATAXE_DUAL_REIFT_DASH = builder.nextAccessor("biped/combat/greataxe_dual_reift_dash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.1f, 0.65f, 0.8f, 1.23f, 3.51f, InteractionHand.MAIN_HAND,
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolR, null),
                                AttackAnimation.JointColliderPair.of(Armatures.BIPED.get().toolL, null))
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.10F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F)))

                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(
                                        0.75F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-0.0F, -0.25F, -2.0F), Armatures.BIPED.get().toolR, 1.4D, 1.4F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));



        // =================================EVIL TACHI=======================================
        EVIL_ODACHI_WALK = builder.nextAccessor("biped/living/evil_odachi_walk", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        EVIL_ODACHI_IDLE = builder.nextAccessor("biped/living/evil_odachi_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        EVIL_TACHI_NEW_IDLE = builder.nextAccessor("biped/living/evil_tachi_new_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));


        EVIL_ODACHI_RUN = builder.nextAccessor("biped/living/evil_odachi_run", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        EVIL_ODACHI_GUARD = builder.nextAccessor("biped/living/evil_odachi_guard", ac ->
                new StaticAnimation(0.25F, true, ac, biped));

        EVIL_ODACHI_JUMP = builder.nextAccessor("biped/living/evil_odachi_jump", ac ->
                new StaticAnimation(0.12F, false, ac, biped));

        EVIL_ODACHI_KNEEL = builder.nextAccessor("biped/living/evil_odachi_kneel", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        EVIL_ODACHI_SNEAK = builder.nextAccessor("biped/living/evil_odachi_sneak", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        EVIL_ODACHI_GUARD_HIT = builder.nextAccessor("biped/living/evil_odachi_guard_hit", ac ->
                new GuardAnimation(0.12F, ac, biped));

        EVIL_ODACHI_PARRY1 = builder.nextAccessor("biped/living/evil_odachi_parry1", ac ->
                new GuardAnimation(0.12F, ac, biped));

        EVIL_ODACHI_PARRY2 = builder.nextAccessor("biped/living/evil_odachi_parry2", ac ->
                new GuardAnimation(0.12F, ac, biped));

        EVIL_ODACHI_NEUTRALIZED = builder.nextAccessor("biped/living/evil_odachi_neutralize", ac ->
                new ActionAnimation(0.12F, ac, biped)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(1.3f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_SHOOT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        1.0F
                                                )


                                        , AnimationEvent.Side.SERVER))
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(0.07f, 0.8f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            int numParticles = 10;
                                            for (int i = 0; i < numParticles; i++) {
                                                if (entity == null) return;
                                                double xOffset = 0;
                                                double yOffset = 0;
                                                double zOffset = 0;
                                                Vec3 basePos = getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, -1F, -0.3F), Armatures.BIPED.get().handR);
                                                List<Vec3> positions = new ArrayList<>();
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handR));
                                                for (Vec3 pos : positions) {
                                                    if (pos != null) {
                                                        Vec3 ovalPos = pos.add(xOffset, yOffset, zOffset);
                                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, ovalPos.x, ovalPos.y, ovalPos.z, entity.getDeltaMovement().x, 0.052F, entity.getDeltaMovement().z);
                                                        if (particle != null) {
                                                            particle.setLifetime(7);
                                                        }
                                                    }
                                                    if (basePos != null) {
                                                        Particle particle1 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y, basePos.z, entity.getDeltaMovement().x, 0.02F, entity.getDeltaMovement().z);
                                                        Particle particle2 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y + 0.26F, basePos.z, entity.getDeltaMovement().x, 0.012F, entity.getDeltaMovement().z);
                                                        if (particle1 != null) {
                                                            particle1.scale(0.92F);
                                                            particle1.setLifetime(13);
                                                        }
                                                        if (particle2 != null) {
                                                            particle2.scale(0.96F);
                                                            particle2.setLifetime(3);
                                                        }
                                                    }

                                                    e.getOriginal().level().addParticle(
                                                            ParticleTypes.SMOKE,
                                                            entity.getX(),
                                                            entity.getY(),
                                                            entity.getZ(),
                                                            0.0, 0.0, -0.1);
                                                }

                                            }
                                        }

                                        , AnimationEvent.Side.CLIENT))


        );
        EVIL_ODACHI_AUTO1 = builder.nextAccessor("biped/combat/evil_odachi_auto1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.1f, 0.3f, 0.45f, 1.6f, 0.65f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.6f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.4f)),

                        new AttackAnimation.Phase(0.67f, 0.6f, 0.68f, 0.9f, 1.6f, 1.0f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.90f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(40))

                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.4f))

                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL),

                        new AttackAnimation.Phase(1.02f, 1.2f, 1.3f, 1.50f, 1.6f, 2.7f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.6f))

                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                )
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );


        EVIL_ODACHI_AUTO3 = builder.nextAccessor("biped/combat/evil_odachi_auto3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.58f, 0.8f, 1.0F,
                        WOMPCollider.EVIL_TACHI_BACK, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.70f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_ROD.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.AIR_BURST)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.2f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );


        EVIL_ODACHI_AUTO4 = builder.nextAccessor("biped/combat/evil_odachi_auto4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.1f, 0.42f, 0.6f, 1.2f, 0.62f,
                                InteractionHand.MAIN_HAND, biped.get().legR, WOMPCollider.EVIL_TACHI_SPECIAL)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.8f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.05f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get()),

                        new AttackAnimation.Phase(0.6f, 0.65f, 0.70f, 0.9f, 1.2f, 0.9f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.85f))

                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE),

                        new AttackAnimation.Phase(1.02f, 1.0f, 1.02f, 1.55f, 1.2f, 5.48f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.60f))

                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(4))
                )
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0.1F, 1.7F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        EVIL_ODACHI_AUTO5 = builder.nextAccessor("biped/combat/evil_odachi_auto5", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.1f, 0.32f, 0.53f, 1.5f, 0.62f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT),

                        new AttackAnimation.Phase(0.9f, 1.15f, 0.95f, 1.2f, 1.8f, 1.7f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.1f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND,EpicFightSounds.WHOOSH_SHARP.get())

                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE),

                        new AttackAnimation.Phase(1.92f, 1.9f, 1.72f, 2.1f, 2.1f, 5.48f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.20f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(4))
                )
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)

                        // TF does that do?
                        .addProperty(AnimationProperty.ActionAnimationProperty.REMOVE_DELTA_MOVEMENT, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0.0F, 2.3F))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        EVIL_ODACHI_AUTO2 = builder.nextAccessor("biped/combat/evil_odachi_auto2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.25f, 0.4f, 0.6F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float) 0.90))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.5f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));


        EVIL_ODACHI_DASH = builder.nextAccessor("biped/combat/evil_odachi_dash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.25f, 0.4f, 0.6F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float) 0.70))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.6f))
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.RESET_PLAYER_COMBO_COUNTER, false)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.2F)
                        .addProperty(WomAnimationProperty.CAN_SPAM,false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));


        EVIL_ODACHI_AIRSLASH = builder.nextAccessor("biped/combat/evil_odachi_airslash", (accessor) ->
                new AirSlashAnimation(0.12F, 0.05f, 0.4f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.LONG)
                        .addProperty(AnimUtils.LAUNCH, new AnimUtils.Launch(1.0D, 30, 2.0F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.3F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0f, 0.60f))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false)


        );

        EVIL_ODACHI_OVERHEADSLASH_CHARGE = builder.nextAccessor("biped/skill/evil_odachi_overheadslash_charge", ac ->
                new ActionAnimation(0.1f, ac, Armatures.BIPED)
                        .newConditionalTimePair((entitypatch) -> entitypatch.getOriginal().isUsingItem() ? 0 : 1, 0.0F, Float.MAX_VALUE)
                        .addConditionalState(0, EntityState.UPDATE_LIVING_MOTION, false)
                        .addConditionalState(1, EntityState.UPDATE_LIVING_MOTION, true)
                        .newTimePair(0.0F, Float.MAX_VALUE).addStateRemoveOld(EntityState.CAN_SWITCH_HAND_ITEM, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(

                                // SFX
                                AnimationEvent.InTimeEvent.create(0.15f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_AMBIENT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        1.0F
                                                )

                                        , AnimationEvent.Side.SERVER))
        );

        EVIL_ODACHI_OVERHEADSLASH_RELEASE = builder.nextAccessor("biped/skill/evil_odachi_overheadslash_release", ac ->
                new BasicMultipleAttackAnimation(0.2f, 0.058f, 0.2f, 0.28f, 0.5f, WOMPCollider.EVIL_TACHI_BUSTER_RELEASE, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_HURT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(7))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE, EpicFightDamageTypeTags.FINISHER, EpicFightDamageTypeTags.IS_MAGIC, DamageTypeTags.BYPASSES_RESISTANCE, WOMDamageType.BLACKOUT))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(

                                //BUZZ
                                AnimationEvent.InTimeEvent.create(0.21f, (e, s, p) ->


                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_BREAK_BLOCK,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        1.1F
                                                )

                                        , AnimationEvent.Side.SERVER)
                        )
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(

                                        0.21F,
                                        Animations.ReusableSources.FRACTURE_GROUND_SIMPLE,
                                        AnimationEvent.Side.CLIENT
                                ).params(new Vec3f(-0.0F, 0.25F, -1.0F), Armatures.BIPED.get().rootJoint, 5.5D, 11.3F))
        );

        EVIL_ODACHI_COUNTER = builder.nextAccessor("biped/skill/evil_odachi_counter", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.058f, 0.60f, 0.61f, 0.9f, WOMPCollider.EVIL_TACHI_COUNTER, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.WITHER_AMBIENT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_HURT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(2))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE, EpicFightDamageTypeTags.FINISHER, EpicFightDamageTypeTags.IS_MAGIC, DamageTypeTags.BYPASSES_RESISTANCE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(


                                //BUZZ
                                AnimationEvent.InTimeEvent.create(0.15f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.BUZZ.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        1.1F
                                                )

                                        , AnimationEvent.Side.SERVER))
        );

        EVIL_ODACHI_BATTOJUTSO = builder.nextAccessor("biped/skill/evil_odachi_battojutso", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.2f, 0.20f, 0.71f, 0.8f, WOMPCollider.EVIL_TACHI_BATTOJUTSO, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.WITHER_SHOOT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.FIREWORK_ROCKET_BLAST)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(8))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20))
                        .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(15))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.2f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.15f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            e.getOriginal().level().addParticle(
                                                    ParticleTypes.FLASH,
                                                    entity.getX(),
                                                    entity.getY() + 1.0,
                                                    entity.getZ(),
                                                    0.0, 0.0, 0.0
                                            );
                                        }
                                        , AnimationEvent.Side.CLIENT)
                        )
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.14f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            e.getOriginal().level().addParticle(
                                                    ParticleTypes.EXPLOSION,
                                                    entity.getX(),
                                                    entity.getY() + 1.0,
                                                    entity.getZ(),
                                                    0.0, 0.0, 0.0
                                            );
                                        }
                                        , AnimationEvent.Side.CLIENT)
                        )
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(0.12f, 0.8f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            int numParticles = 3;
                                            for (int i = 0; i < numParticles; i++) {
                                                if (entity == null) return;

                                                RandomSource random = RandomSource.create();
                                                float L = -0.1F;
                                                float R = 0.1F;
                                                double xOffset = (random.nextDouble() - 0.3) * 0.3;
                                                double yOffset = (random.nextDouble() - random.nextDouble()) * 0.3D;
                                                double zOffset = (random.nextDouble() - 0.3) * 0.3;
                                                Vec3 basePos = getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, -1F, -0.3F), Armatures.BIPED.get().rootJoint);
                                                List<Vec3> positions = new ArrayList<>();
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(L, 0F, 0.6F), Armatures.BIPED.get().head));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(R, 0F, 0.6F), Armatures.BIPED.get().head));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(L, 0.06F, 0.1F), Armatures.BIPED.get().chest));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(R, 0.06F, 0.1F), Armatures.BIPED.get().chest));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handL));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handR));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.2F, 0.2F), Armatures.BIPED.get().legL));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.2F, 0.2F), Armatures.BIPED.get().legR));
                                                for (Vec3 pos : positions) {
                                                    if (pos != null) {
                                                        Vec3 ovalPos = pos.add(xOffset, yOffset, zOffset);
                                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, ovalPos.x, ovalPos.y, ovalPos.z, entity.getDeltaMovement().x, 0.052F, entity.getDeltaMovement().z);
                                                        if (particle != null) {
                                                            particle.setLifetime(7);
                                                        }
                                                    }
                                                    if (basePos != null) {
                                                        Particle particle1 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y, basePos.z, entity.getDeltaMovement().x, 0.02F, entity.getDeltaMovement().z);
                                                        Particle particle2 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y + 0.26F, basePos.z, entity.getDeltaMovement().x, 0.012F, entity.getDeltaMovement().z);
                                                        if (particle1 != null) {
                                                            particle1.scale(0.92F);
                                                            particle1.setLifetime(13);
                                                        }
                                                        if (particle2 != null) {
                                                            particle2.scale(0.96F);
                                                            particle2.setLifetime(3);
                                                        }
                                                    }

                                                    e.getOriginal().level().addParticle(
                                                            ParticleTypes.SMOKE,
                                                            entity.getX(),
                                                            entity.getY(),
                                                            entity.getZ(),
                                                            0.0, 0.0, -0.1);
                                                }

                                            }
                                        }

                                        , AnimationEvent.Side.CLIENT))

        );


        EVIL_ODACHI_BEAAAMMMM = builder.nextAccessor("biped/skill/evil_beam", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.658f, 0.728f, 0.9f, 1.2f, WOMPCollider.EVIL_TACHI_RAY, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK)
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE, EpicFightDamageTypeTags.BYPASS_DODGE, EpicFightDamageTypeTags.FINISHER, EpicFightDamageTypeTags.EXECUTION, EpicFightDamageTypeTags.UNBLOCKALBE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true) // remove if fault
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                //BUZZ
                                AnimationEvent.InTimeEvent.create(0.15f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.BUZZ.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(0.66f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.LASER_BLAST.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(0.66F, (entitypatch, self, params) -> {
                                    LivingEntity entity = entitypatch.getOriginal();

                                    // Bone matrix only for world spawn position of particle
                                    OpenMatrix4f originMatrix = entitypatch.getArmature().getBoundTransformFor(
                                            entitypatch.getAnimator().getPose(-0.5F),
                                            Armatures.BIPED.get().toolR
                                    );

                                    originMatrix.translate(new Vec3f(0.0F, 0.0F, 0.3F));

                                    OpenMatrix4f yawCorrection = new OpenMatrix4f().rotate(
                                            (float) -Math.toRadians(entitypatch.getYRot() + 180.0F),
                                            new Vec3f(0.0F, 1.0F, 0.0F)
                                    );
                                    OpenMatrix4f.mul(yawCorrection, originMatrix, originMatrix);

                                    double worldX = originMatrix.m30 + entity.getX();
                                    double worldY = originMatrix.m31 + entity.getY();
                                    double worldZ = originMatrix.m32 + entity.getZ();

                                    //get direction from yBodyRot
                                    float yawRad = (float) Math.toRadians(entity.yBodyRot);
                                    float boneForwardX = (float) -Math.sin(yawRad);
                                    float boneForwardY = 0.0F;
                                    float boneForwardZ = (float) Math.cos(yawRad);


                                    float rightX = (float) Math.cos(yawRad);
                                    float rightY = 0.0F;
                                    float rightZ = (float) Math.sin(yawRad);

                                    float upX = 0.0F;
                                    float upY = 1.0F;
                                    float upZ = 0.0F;

                                    float beamRange = 20.0F;
                                    int particleCount = 80;
                                    Random rand = new Random();

                                    for (int i = 0; i < particleCount; i++) {
                                        double theta = Math.PI * 2 * rand.nextDouble();

                                        float radialX = (float) (rightX * Math.cos(theta) + upX * Math.sin(theta));
                                        float radialY = (float) (rightY * Math.cos(theta) + upY * Math.sin(theta));
                                        float radialZ = (float) (rightZ * Math.cos(theta) + upZ * Math.sin(theta));

                                        float speed = 0.80F;
                                        float forwardDrift = 0.09F;

                                        entity.level().addParticle(
                                                new DustParticleOptions(new Vector3f(0.0F, 0.0F, 0.0F), 1.5F),
                                                worldX, worldY, worldZ,
                                                radialX * speed + boneForwardX * forwardDrift,
                                                radialY * speed + boneForwardY * forwardDrift,
                                                radialZ * speed + boneForwardZ * forwardDrift
                                        );

                                    }

                                    if (ModList.get().isLoaded("wom")) {
                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(
                                                WOMParticles.BLACK_LASER.get(), worldX, worldY, worldZ,
                                                worldX + boneForwardX * beamRange,
                                                worldY + boneForwardY * beamRange,
                                                worldZ + boneForwardZ * beamRange
                                        );
                                    }

                                }, AnimationEvent.Side.CLIENT))

                        .addEvents(
                                AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS,
                                AnimationEvent.SimpleEvent.create(
                                        (e, s, p) ->
                                                e.getOriginal().addEffect(new MobEffectInstance(EpicFightMobEffects.STUN_IMMUNITY.get(), 4, 2)), AnimationEvent.Side.SERVER
                                ))
        );

        EVIL_TACHI_NEW_DFB_WINDUP = builder.nextAccessor("biped/skill/evil_tachi_new_dfb_windup", ac ->
                new StaticAnimation(0.12F, false, ac, biped)
                        .newConditionalTimePair((entitypatch) -> entitypatch.getOriginal().isUsingItem() ? 0 : 1, 0.0F, Float.MAX_VALUE)
                        .addConditionalState(0, EntityState.UPDATE_LIVING_MOTION, false)
                        .addConditionalState(1, EntityState.UPDATE_LIVING_MOTION, true)
                        .newTimePair(0.0F, Float.MAX_VALUE).addStateRemoveOld(EntityState.CAN_SWITCH_HAND_ITEM, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(

                                // SFX
                                AnimationEvent.InTimeEvent.create(0.15f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_AMBIENT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        1.0F
                                                )

                                        , AnimationEvent.Side.SERVER))
        );

        EVIL_TACHI_NEW_DFB_RELEASE = builder.nextAccessor("biped/skill/evil_tachi_new_dfb_release", ac ->
                new BasicMultipleAttackAnimation(0.2f, 0.058f, 0.15f, 0.35f, 0.5f, null, biped.get().toolR, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(2))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE, EpicFightDamageTypeTags.FINISHER, DamageTypeTags.BYPASSES_RESISTANCE, WOMDamageType.BLACKOUT))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
        );

        EVIL_TACHI_NEW_AUTO1 = builder.nextAccessor("biped/combat/evil_tachi_new_auto1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.5f, 0.65F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.10f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.6f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        EVIL_TACHI_NEW_AUTO1_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_auto1_skill", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.55f, 0.75f, 1.0F,
                        WOMPCollider.EVIL_TACHI_BACK, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.70f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_ROD.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.AIR_BURST)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.RESET_PLAYER_COMBO_COUNTER,false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        EVIL_TACHI_NEW_AUTO2 = builder.nextAccessor("biped/combat/evil_tachi_new_auto2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.35f, 0.68f, 0.7F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.10f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        EVIL_TACHI_NEW_AUTO2_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_auto2_skill", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.7f, 0.85f, 0.95F,
                        null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.50f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.6f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.setter(100))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.RESET_PLAYER_COMBO_COUNTER,false)

                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE,true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        EVIL_TACHI_NEW_AUTO3 = builder.nextAccessor("biped/combat/evil_tachi_new_auto3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.1f, 0.5f, 0.7f, 1.3f, 0.7f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.8f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE,StunType.LONG),

                        new AttackAnimation.Phase(0.7f, 0.2f, 0.9f, 1.15f, 1.3f, 5.7f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                )
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        EVIL_TACHI_NEW_AUTO3_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_auto3_skill", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.59f, 0.78f, 0.95F,
                        WOMPCollider.EVIL_TACHI_BACK, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.90f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_ROD.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5.8f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE))
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.0F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.RESET_PLAYER_COMBO_COUNTER,false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        EVIL_TACHI_NEW_AUTO4 = builder.nextAccessor("biped/combat/evil_tachi_new_auto4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.5f, 0.7f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.10f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(2.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE,EpicFightParticles.BLADE_RUSH_SKILL)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        EVIL_TACHI_NEW_AUTO4_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_auto4_skill", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.1f, 0.8f, 0.9f, 1.2f, WOMPCollider.EVIL_TACHI_RAY, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 2.80f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.KNOCKDOWN)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE, EpicFightDamageTypeTags.BYPASS_DODGE, EpicFightDamageTypeTags.UNBLOCKALBE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addEvents(
                                WingParticles.burst(0.8F)
                        )
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true) // remove if fault
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                //BUZZ
                                AnimationEvent.InTimeEvent.create(0.05f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.BUZZ.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.8F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(0.85f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.LASER_BLAST.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(3.03f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.WHOOSH.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        1.1F
                                                )


                                        , AnimationEvent.Side.SERVER),



                                AnimationEvent.InTimeEvent.create(0.85F, (entitypatch, self, params) -> {
                                    LivingEntity entity = entitypatch.getOriginal();

                                    OpenMatrix4f originMatrix = entitypatch.getArmature().getBoundTransformFor(
                                            entitypatch.getAnimator().getPose(0.0F),
                                            Armatures.BIPED.get().toolL
                                    );

                                    originMatrix.translate(new Vec3f(0.0F, 0.0F, 0.3F));

                                    OpenMatrix4f yawCorrection = new OpenMatrix4f().rotate(
                                            (float) -Math.toRadians(entitypatch.getYRot() + 180.0F),
                                            new Vec3f(0.0F, 1.0F, 0.0F)
                                    );
                                    OpenMatrix4f.mul(yawCorrection, originMatrix, originMatrix);

                                    double worldX = originMatrix.m30 + entity.getX();
                                    double worldY = originMatrix.m31 + entity.getY();
                                    double worldZ = originMatrix.m32 + entity.getZ();

                                    //get direction from yBodyRot
                                    float yawRad = (float) Math.toRadians(entity.yBodyRot);
                                    float boneForwardX = (float) -Math.sin(yawRad);
                                    float boneForwardY = 0.0F;
                                    float boneForwardZ = (float) Math.cos(yawRad);


                                    float rightX = (float) Math.cos(yawRad);
                                    float rightY = 0.0F;
                                    float rightZ = (float) Math.sin(yawRad);

                                    float upX = 0.0F;
                                    float upY = 1.0F;
                                    float upZ = 0.0F;

                                    float beamRange = 20.0F;
                                    int particleCount = 80;
                                    Random rand = new Random();

                                    for (int i = 0; i < particleCount; i++) {
                                        double theta = Math.PI * 2 * rand.nextDouble();

                                        float radialX = (float) (rightX * Math.cos(theta) + upX * Math.sin(theta));
                                        float radialY = (float) (rightY * Math.cos(theta) + upY * Math.sin(theta));
                                        float radialZ = (float) (rightZ * Math.cos(theta) + upZ * Math.sin(theta));

                                        float speed = 0.80F;
                                        float forwardDrift = 0.09F;

                                        entity.level().addParticle(
                                                new DustParticleOptions(new Vector3f(0.0F, 0.0F, 0.0F), 1.5F),
                                                worldX, worldY, worldZ,
                                                radialX * speed + boneForwardX * forwardDrift,
                                                radialY * speed + boneForwardY * forwardDrift,
                                                radialZ * speed + boneForwardZ * forwardDrift
                                        );

                                    }

                                    if (ModList.get().isLoaded("wom")) {
                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(
                                                WOMParticles.BLACK_LASER.get(), worldX, worldY, worldZ,
                                                worldX + boneForwardX * beamRange,
                                                worldY + boneForwardY * beamRange,
                                                worldZ + boneForwardZ * beamRange
                                        );
                                    }

                                }, AnimationEvent.Side.CLIENT))

                        .addEvents(
                                AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS,
                                AnimationEvent.SimpleEvent.create(
                                        (e, s, p) ->
                                                e.getOriginal().addEffect(new MobEffectInstance(EpicFightMobEffects.STUN_IMMUNITY.get(), 20, 2)), AnimationEvent.Side.SERVER
                                )));

        EVIL_TACHI_NEW_AUTO1_SKILL_B = builder.nextAccessor("biped/skill/evil_tachi_new_auto1_skill_b", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.1f, 0.6f, 0.7f, 0.9f, WOMPCollider.EVIL_TACHI_RAY, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.80f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(3.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE, EpicFightDamageTypeTags.BYPASS_DODGE, EpicFightDamageTypeTags.UNBLOCKALBE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addEvents(
                                WingParticles.burst(0.6F)
                        )
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true) // remove if fault
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                //BUZZ
                                AnimationEvent.InTimeEvent.create(0.05f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.BUZZ.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.8F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(0.6f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        EpicFightSounds.LASER_BLAST.get(),
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(0.6F, (entitypatch, self, params) -> {
                                    LivingEntity entity = entitypatch.getOriginal();

                                    OpenMatrix4f originMatrix = entitypatch.getArmature().getBoundTransformFor(
                                            entitypatch.getAnimator().getPose(0.0F),
                                            Armatures.BIPED.get().toolL
                                    );

                                    originMatrix.translate(new Vec3f(0.0F, 0.0F, 0.3F));

                                    OpenMatrix4f yawCorrection = new OpenMatrix4f().rotate(
                                            (float) -Math.toRadians(entitypatch.getYRot() + 180.0F),
                                            new Vec3f(0.0F, 1.0F, 0.0F)
                                    );
                                    OpenMatrix4f.mul(yawCorrection, originMatrix, originMatrix);

                                    double worldX = originMatrix.m30 + entity.getX();
                                    double worldY = originMatrix.m31 + entity.getY();
                                    double worldZ = originMatrix.m32 + entity.getZ();

                                    //get direction from yBodyRot
                                    float yawRad = (float) Math.toRadians(entity.yBodyRot);
                                    float boneForwardX = (float) -Math.sin(yawRad);
                                    float boneForwardY = 0.0F;
                                    float boneForwardZ = (float) Math.cos(yawRad);


                                    float rightX = (float) Math.cos(yawRad);
                                    float rightY = 0.0F;
                                    float rightZ = (float) Math.sin(yawRad);

                                    float upX = 0.0F;
                                    float upY = 1.0F;
                                    float upZ = 0.0F;

                                    float beamRange = 20.0F;
                                    int particleCount = 80;
                                    Random rand = new Random();

                                    for (int i = 0; i < particleCount; i++) {
                                        double theta = Math.PI * 2 * rand.nextDouble();

                                        float radialX = (float) (rightX * Math.cos(theta) + upX * Math.sin(theta));
                                        float radialY = (float) (rightY * Math.cos(theta) + upY * Math.sin(theta));
                                        float radialZ = (float) (rightZ * Math.cos(theta) + upZ * Math.sin(theta));

                                        float speed = 0.80F;
                                        float forwardDrift = 0.09F;

                                        entity.level().addParticle(
                                                new DustParticleOptions(new Vector3f(0.0F, 0.0F, 0.0F), 1.5F),
                                                worldX, worldY, worldZ,
                                                radialX * speed + boneForwardX * forwardDrift,
                                                radialY * speed + boneForwardY * forwardDrift,
                                                radialZ * speed + boneForwardZ * forwardDrift
                                        );

                                    }

                                    if (ModList.get().isLoaded("wom")) {
                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(
                                                WOMParticles.BLACK_LASER.get(), worldX, worldY, worldZ,
                                                worldX + boneForwardX * beamRange,
                                                worldY + boneForwardY * beamRange,
                                                worldZ + boneForwardZ * beamRange
                                        );
                                    }

                                }, AnimationEvent.Side.CLIENT))

                        .addEvents(
                                AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS,
                                AnimationEvent.SimpleEvent.create(
                                        (e, s, p) ->
                                                e.getOriginal().addEffect(new MobEffectInstance(EpicFightMobEffects.STUN_IMMUNITY.get(), 20, 2)), AnimationEvent.Side.SERVER
                                )));

        EVIL_ODACHI_BURST = builder.nextAccessor("biped/skill/evil_tachi_burst", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.1f, 1.95f, 2.1f, 2.8f, WOMPCollider.EVIL_TACHI_BURST, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 3.40f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder( 15f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder( 30f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(
                                EpicFightDamageTypeTags.WEAPON_INNATE,
                                EpicFightDamageTypeTags.BYPASS_DODGE,
                                EpicFightDamageTypeTags.GUARD_PUNCTURE,
                                EpicFightDamageTypeTags.UNBLOCKALBE))

                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.NO_GRAVITY_TIME,TimePairList.create(1.1f,1.7f))
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                WingParticles.create(0.2F, 1.9F, 2.5F),
                                WingParticles.burst(1.95F),
                                //BUZZ
                                AnimationEvent.InTimeEvent.create(0.4f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_SHOOT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.8F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(1.2f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_AMBIENT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(1.95f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.FIREWORK_ROCKET_BLAST,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(1.95f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_BREAK_BLOCK,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.9F
                                                )


                                        , AnimationEvent.Side.SERVER),

                                AnimationEvent.InTimeEvent.create(
                                        1.95f,
                                        (e, s, p) -> {
                                            LivingEntity entity = e.getOriginal();
                                            if (entity == null) return;

                                            Vec3 hand = JointTrack.getJointWithTranslation(
                                                    entity,
                                                    new Vec3f(0.0F, 0.0F, 0.0F),
                                                    Armatures.BIPED.get().handR,
                                                    1.0F);
                                            if (hand == null) {
                                                hand = new Vec3(entity.getX(), entity.getY() + 1.0D, entity.getZ());
                                            }

                                            RandomSource random = entity.getRandom();

                                            for (int i = 0; i < 260; i++) {
                                                double angle = random.nextDouble() * Math.PI * 2.0D;
                                                double speed = 0.1D + random.nextDouble() * 0.7D;

                                                entity.level().addParticle(ParticleTypes.SMOKE,
                                                        hand.x + (random.nextDouble() - 0.5D) * 0.2D,
                                                        hand.y + (random.nextDouble() - 0.5D) * 0.2D,
                                                        hand.z + (random.nextDouble() - 0.5D) * 0.2D,
                                                        Math.cos(angle) * speed,
                                                        (random.nextDouble() - 0.3D) * 0.3D,
                                                        Math.sin(angle) * speed);
                                            }

                                            for (int i = 0; i < 260; i++) {
                                                double angle = random.nextDouble() * Math.PI * 2.0D;
                                                double speed = 0.6D + random.nextDouble() * 0.9D;

                                                entity.level().addParticle(ParticleTypes.LARGE_SMOKE,
                                                        hand.x + (random.nextDouble() - 0.5D) * 0.4D,
                                                        hand.y + (random.nextDouble() - 0.5D) * 0.4D,
                                                        hand.z + (random.nextDouble() - 0.5D) * 0.4D,
                                                        Math.cos(angle) * speed,
                                                        (random.nextDouble() - 0.5D) * 0.15D,
                                                        Math.sin(angle) * speed);
                                            }
                                        },
                                        AnimationEvent.Side.CLIENT
                                ),

                                AnimationEvent.InTimeEvent.create(3.1f, (e, s, p) ->
                                                e.getOriginal().level().playSound(
                                                        null,
                                                        e.getOriginal().blockPosition(),
                                                        SoundEvents.WITHER_SHOOT,
                                                        SoundSource.PLAYERS,
                                                        1.0F,
                                                        0.7F
                                                )


                                        , AnimationEvent.Side.SERVER)
                                )

                        .addEvents(
                                AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS,
                                AnimationEvent.SimpleEvent.create(
                                        (e, s, p) ->
                                                e.getOriginal().addEffect(new MobEffectInstance(EpicFightMobEffects.STUN_IMMUNITY.get(),
                                                        80, 2, true,false,false)), AnimationEvent.Side.SERVER
                                ))
                        .addEvents(
                                AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS,
                                AnimationEvent.SimpleEvent.create(
                                        (e, s, p) ->
                                                e.getOriginal().addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,
                                                        80, 2, true,false,false)), AnimationEvent.Side.SERVER
                                ))
    );

        EVIL_TACHI_NEW_BATTOJUTSO = builder.nextAccessor("biped/skill/evil_tachi_new_battojutso", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.2f, 0.20f, 0.71f, 0.9f, WOMPCollider.EVIL_TACHI_BATTOJUTSO, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.WITHER_SHOOT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.FIREWORK_ROCKET_BLAST)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(8))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20))
                        .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(15))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.2f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE,EpicFightDamageTypeTags.GUARD_PUNCTURE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.15f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            e.getOriginal().level().addParticle(
                                                    ParticleTypes.FLASH,
                                                    entity.getX(),
                                                    entity.getY() + 1.0,
                                                    entity.getZ(),
                                                    0.0, 0.0, 0.0
                                            );
                                        }
                                        , AnimationEvent.Side.CLIENT)
                        )
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.14f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            e.getOriginal().level().addParticle(
                                                    ParticleTypes.EXPLOSION,
                                                    entity.getX(),
                                                    entity.getY() + 1.0,
                                                    entity.getZ(),
                                                    0.0, 0.0, 0.0
                                            );
                                        }
                                        , AnimationEvent.Side.CLIENT)
                        )
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(0.12f, 0.8f, (e, s, p) -> {
                                    LivingEntity entity = e.getOriginal();
                                    if (entity == null) return;

                                    RandomSource random = entity.getRandom();
                                    var engine = Minecraft.getInstance().particleEngine;
                                    var arm = Armatures.BIPED.get();

                                    double dx = entity.getX() - entity.xo;
                                    double dy = entity.getY() - entity.yo;
                                    double dz = entity.getZ() - entity.zo;
                                    double speed = Math.sqrt(dx * dx + dz * dz);

                                    double backX, backZ;
                                    if (speed > 0.02D) {
                                        backX = -dx / speed;
                                        backZ = -dz / speed;
                                    } else {
                                        double yaw = Math.toRadians(entity.yBodyRot);
                                        backX = Math.sin(yaw);
                                        backZ = -Math.cos(yaw);
                                    }

                                    for (int i = 0; i < 4; i++) {
                                        double t = random.nextDouble();
                                        double px = entity.xo + dx * t + random.nextGaussian() * 0.2D;
                                        double py = entity.yo + dy * t + random.nextDouble() * entity.getBbHeight() * 0.9D;
                                        double pz = entity.zo + dz * t + random.nextGaussian() * 0.2D;

                                        double drift = 0.02D + random.nextDouble() * 0.05D;
                                        Particle particle = engine.createParticle(ParticleTypes.SMOKE, px, py, pz,
                                                backX * drift + random.nextGaussian() * 0.03D,
                                                (random.nextDouble() - 0.3D) * 0.05D,
                                                backZ * drift + random.nextGaussian() * 0.03D);
                                        if (particle != null) {
                                            particle.setLifetime(10 + random.nextInt(8));
                                            particle.scale(0.8F + random.nextFloat() * 0.4F);
                                        }
                                    }

                                    Vec3[] joints = {
                                            JointTrack.getJointWithTranslation(entity, new Vec3f(0F, 0.06F, 0.1F), arm.chest, 1.0F),
                                            JointTrack.getJointWithTranslation(entity, new Vec3f(0F, 0F, 0.3F), arm.head, 1.0F),
                                            JointTrack.getJointWithTranslation(entity, new Vec3f(0F, 0.6F, 0F), arm.handL, 1.0F),
                                            JointTrack.getJointWithTranslation(entity, new Vec3f(0F, 0.6F, 0F), arm.handR, 1.0F),
                                            JointTrack.getJointWithTranslation(entity, new Vec3f(0F, 0.2F, 0.2F), arm.legL, 1.0F),
                                            JointTrack.getJointWithTranslation(entity, new Vec3f(0F, 0.2F, 0.2F), arm.legR, 1.0F)
                                    };

                                    for (Vec3 pos : joints) {
                                        if (pos == null) continue;

                                        double drift = 0.03D + random.nextDouble() * 0.06D;
                                        Particle particle = engine.createParticle(ParticleTypes.SMOKE,
                                                pos.x + random.nextGaussian() * 0.1D,
                                                pos.y + random.nextGaussian() * 0.1D,
                                                pos.z + random.nextGaussian() * 0.1D,
                                                backX * drift + random.nextGaussian() * 0.04D,
                                                random.nextGaussian() * 0.03D + 0.02D,
                                                backZ * drift + random.nextGaussian() * 0.04D);
                                        if (particle != null) {
                                            particle.setLifetime(7 + random.nextInt(7));
                                        }
                                    }
                                }, AnimationEvent.Side.CLIENT)
                        )

        );

        EVIL_TACHI_NEW_BATTOJUTSO_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_battojutso_skill", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.3f, 0.6f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.40f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP.get())
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        EVIL_TACHI_NEW_DASH = builder.nextAccessor("biped/combat/evil_tachi_new_dash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.4f, 0.73f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.10f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        EVIL_TACHI_NEW_DASH_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_dash_skill", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.0f, 0.38f, 0.6f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier( 1.40f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP.get())
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        EVIL_TACHI_NEW_AIRSLASH = builder.nextAccessor("biped/combat/evil_tachi_new_airslash", (accessor) ->
                new AirSlashAnimation(0.12F, 0.05f, 0.4f, 0.9F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD)
                        .addProperty(AnimUtils.LAUNCH, new AnimUtils.Launch(1.0D, 30, 2.0F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.3F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(0f, 0.65f))
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, false)

        );

        EVIL_TACHI_NEW_AIRSLASH_SKILL = builder.nextAccessor("biped/skill/evil_tachi_new_airslash_skill", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.2f, 0.57f, 0.81f, 0.99f, WOMPCollider.EVIL_TACHI_BATTOJUTSO, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.WITHER_SHOOT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.FIREWORK_ROCKET_BLAST)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(0.8f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20))
                        .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(5))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.2f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.LONG)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.AttackAnimationProperty.RESET_PLAYER_COMBO_COUNTER, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.55f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            e.getOriginal().level().addParticle(
                                                    ParticleTypes.EXPLOSION,
                                                    entity.getX(),
                                                    entity.getY() + 1.0,
                                                    entity.getZ(),
                                                    0.0, 0.0, 0.0
                                            );
                                        }
                                        , AnimationEvent.Side.CLIENT)
                        )
                        .addEvents(AnimationEvent.InTimeEvent.create(
                                0.55F,
                                (entityPatch, animation, params) -> {
                                    var entity = entityPatch.getOriginal();

                                    entity.level().addParticle(
                                            EpicFightParticles.WHITE_AFTERIMAGE.get(),
                                            entity.getX(),
                                            entity.getY(),
                                            entity.getZ(),
                                            Double.longBitsToDouble(entity.getId()),
                                            0.0D,
                                            0.0D
                                    );
                                },
                                AnimationEvent.Side.CLIENT
                        ))
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(0.4f, 0.8f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            int numParticles = 3;
                                            for (int i = 0; i < numParticles; i++) {
                                                if (entity == null) return;

                                                RandomSource random = RandomSource.create();
                                                float L = -0.1F;
                                                float R = 0.1F;
                                                double xOffset = (random.nextDouble() - 0.3) * 0.3;
                                                double yOffset = (random.nextDouble() - random.nextDouble()) * 0.3D;
                                                double zOffset = (random.nextDouble() - 0.3) * 0.3;
                                                Vec3 basePos = getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, -1F, -0.3F), Armatures.BIPED.get().rootJoint);
                                                List<Vec3> positions = new ArrayList<>();
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(L, 0F, 0.6F), Armatures.BIPED.get().head));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(R, 0F, 0.6F), Armatures.BIPED.get().head));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(L, 0.06F, 0.1F), Armatures.BIPED.get().chest));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(R, 0.06F, 0.1F), Armatures.BIPED.get().chest));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handL));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handR));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.2F, 0.2F), Armatures.BIPED.get().legL));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.2F, 0.2F), Armatures.BIPED.get().legR));
                                                for (Vec3 pos : positions) {
                                                    if (pos != null) {
                                                        Vec3 ovalPos = pos.add(xOffset, yOffset, zOffset);
                                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, ovalPos.x, ovalPos.y, ovalPos.z, entity.getDeltaMovement().x, 0.052F, entity.getDeltaMovement().z);
                                                        if (particle != null) {
                                                            particle.setLifetime(7);
                                                        }
                                                    }
                                                    if (basePos != null) {
                                                        Particle particle1 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y, basePos.z, entity.getDeltaMovement().x, 0.02F, entity.getDeltaMovement().z);
                                                        Particle particle2 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y + 0.26F, basePos.z, entity.getDeltaMovement().x, 0.012F, entity.getDeltaMovement().z);
                                                        if (particle1 != null) {
                                                            particle1.scale(0.92F);
                                                            particle1.setLifetime(13);
                                                        }
                                                        if (particle2 != null) {
                                                            particle2.scale(0.96F);
                                                            particle2.setLifetime(3);
                                                        }
                                                    }

                                                    e.getOriginal().level().addParticle(
                                                            ParticleTypes.SMOKE,
                                                            entity.getX(),
                                                            entity.getY(),
                                                            entity.getZ(),
                                                            0.0, 0.0, -0.1);
                                                }

                                            }
                                        }

                                        , AnimationEvent.Side.CLIENT))

        );
        EVIL_TACHI_NEW_AIRSLASH_SKILL2 = builder.nextAccessor("biped/skill/evil_tachi_new_airslash_skill2", ac ->
                new BasicMultipleAttackAnimation(0.1f, 0.2f, 0.2f, 0.45f, 0.7f, WOMPCollider.EVIL_TACHI_BATTOJUTSO, biped.get().rootJoint, ac, biped)

                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.WITHER_SHOOT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.FIREWORK_ROCKET_BLAST)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20))
                        .addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(5))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.5f))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.AttackAnimationProperty.RESET_PLAYER_COMBO_COUNTER, false)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, Animations.ReusableSources.CONSTANT_ONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.CANCELABLE_MOVE, false)
                        .addEvents(
                                AnimationEvent.InTimeEvent.create(0.2f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            e.getOriginal().level().addParticle(
                                                    ParticleTypes.EXPLOSION,
                                                    entity.getX(),
                                                    entity.getY() + 1.0,
                                                    entity.getZ(),
                                                    0.0, 0.0, 0.0
                                            );
                                        }
                                        , AnimationEvent.Side.CLIENT)
                        )
                        .addEvents(AnimationEvent.InTimeEvent.create(
                                0.2F,
                                (entityPatch, animation, params) -> {
                                    var entity = entityPatch.getOriginal();

                                    entity.level().addParticle(
                                            EpicFightParticles.WHITE_AFTERIMAGE.get(),
                                            entity.getX(),
                                            entity.getY(),
                                            entity.getZ(),
                                            Double.longBitsToDouble(entity.getId()),
                                            0.0D,
                                            0.0D
                                    );
                                },
                                AnimationEvent.Side.CLIENT
                        ))
                        .addEvents(
                                AnimationEvent.InPeriodEvent.create(0.12f, 0.5f, (e, s, p) -> {
                                            var entity = e.getOriginal();
                                            int numParticles = 3;
                                            for (int i = 0; i < numParticles; i++) {
                                                if (entity == null) return;

                                                RandomSource random = RandomSource.create();
                                                float L = -0.1F;
                                                float R = 0.1F;
                                                double xOffset = (random.nextDouble() - 0.3) * 0.3;
                                                double yOffset = (random.nextDouble() - random.nextDouble()) * 0.3D;
                                                double zOffset = (random.nextDouble() - 0.3) * 0.3;
                                                Vec3 basePos = getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, -1F, -0.3F), Armatures.BIPED.get().rootJoint);
                                                List<Vec3> positions = new ArrayList<>();
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(L, 0F, 0.6F), Armatures.BIPED.get().head));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(R, 0F, 0.6F), Armatures.BIPED.get().head));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(L, 0.06F, 0.1F), Armatures.BIPED.get().chest));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(R, 0.06F, 0.1F), Armatures.BIPED.get().chest));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handL));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.6F, 0F), Armatures.BIPED.get().handR));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.2F, 0.2F), Armatures.BIPED.get().legL));
                                                positions.add(getJointWithTranslation(Minecraft.getInstance().player, entity, new Vec3f(0F, 0.2F, 0.2F), Armatures.BIPED.get().legR));
                                                for (Vec3 pos : positions) {
                                                    if (pos != null) {
                                                        Vec3 ovalPos = pos.add(xOffset, yOffset, zOffset);
                                                        Particle particle = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, ovalPos.x, ovalPos.y, ovalPos.z, entity.getDeltaMovement().x, 0.052F, entity.getDeltaMovement().z);
                                                        if (particle != null) {
                                                            particle.setLifetime(7);
                                                        }
                                                    }
                                                    if (basePos != null) {
                                                        Particle particle1 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y, basePos.z, entity.getDeltaMovement().x, 0.02F, entity.getDeltaMovement().z);
                                                        Particle particle2 = Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.SMOKE, basePos.x, basePos.y + 0.26F, basePos.z, entity.getDeltaMovement().x, 0.012F, entity.getDeltaMovement().z);
                                                        if (particle1 != null) {
                                                            particle1.scale(0.92F);
                                                            particle1.setLifetime(13);
                                                        }
                                                        if (particle2 != null) {
                                                            particle2.scale(0.96F);
                                                            particle2.setLifetime(3);
                                                        }
                                                    }

                                                    e.getOriginal().level().addParticle(
                                                            ParticleTypes.SMOKE,
                                                            entity.getX(),
                                                            entity.getY(),
                                                            entity.getZ(),
                                                            0.0, 0.0, -0.1);
                                                }

                                            }
                                        }

                                        , AnimationEvent.Side.CLIENT))

        );






        // ============================ HOLLOW LONGSWORD ================================


        HOLLOW_GUARD_STANCE_IDLE = builder.nextAccessor("biped/living/hollow_guard_stance_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        HOLLOW_OCHS_WALK = builder.nextAccessor("biped/living/hollow_walk", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        HOLLOW_OCHS_RUN = builder.nextAccessor("biped/living/hollow_run", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        HOLLOW_ONEHANDED_IDLE = builder.nextAccessor("biped/living/hollow_onehanded_idle", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        HOLLOW_ONEHANDED_WALK = builder.nextAccessor("biped/living/hollow_onehanded_walk", ac ->
                new StaticAnimation(0.12F, true, ac, biped));

        HOLLOW_GUARD_STANCE_AUTO1 = builder.nextAccessor("biped/combat/hollow_guard_stance_att1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.21F, 0.35F, 0.5F, 0.83F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.0F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_GUARD_STANCE_AUTO2 = builder.nextAccessor("biped/combat/hollow_guard_stance_att2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.18F, 0.18F, 0.3F, 0.53F, WOMPCollider.SHIELD, biped.get().toolL, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD)
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.4F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_GUARD_STANCE_AUTO3 = builder.nextAccessor("biped/combat/hollow_guard_stance_att3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.61F, 0.58F, 0.7F, 0.93F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_GUARD_STANCE_AUTO4 = builder.nextAccessor("biped/combat/hollow_guard_stance_att4", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.21F, 0.15F, 0.3F, 0.53F, WOMPCollider.SHIELD, biped.get().toolL, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.4F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(5F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                        .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_GUARD_STANCE_AUTO5 = builder.nextAccessor("biped/combat/hollow_guard_stance_att5", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.61F, 0.5F, 0.75F, 1.33F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1.4F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_GUARD_STANCE_AIRSLASH = builder.nextAccessor("biped/combat/hollow_guard_stance_airslash", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.31F, 0.33F, 0.48F, 0.83F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.2F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_GUARD_STANCE_DASH = builder.nextAccessor("biped/combat/hollow_guard_stance_phalanx", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.2f, 0.2f, 0.3f, 1f, 0.3f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.50f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT),

                        new AttackAnimation.Phase(0.3f, 0.3f, 0.3f, 0.4f, 1f, 0.4f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE),

                        new AttackAnimation.Phase(0.4f, 0.5f, 0.4f, 0.5f, 1f, 0.5f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE),

                        new AttackAnimation.Phase(0.5f, 0.6f, 0.6f, 0.7f, 1f, 0.7f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT),

                        new AttackAnimation.Phase(0.7f, 0.7f, 0.7f, 0.78f, 1f, 0.78f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.2f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT),

                        new AttackAnimation.Phase(0.78f, 1.9f, 0.78f, 0.9f, 1f, 5.48f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.50f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(1))
                )
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );
        HOLLOW_GUARD_STANCE_COUNTER = builder.nextAccessor("biped/combat/hollow_guard_stance_counter", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, accessor, biped,
                        new AttackAnimation.Phase(0.0f, 0.35f, 0.35f, 0.45f, 0.9f, 0.5f,
                                InteractionHand.MAIN_HAND, biped.get().toolL, WOMPCollider.SHIELD)
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.20f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLUNT_HIT_HARD.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_BIG.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT),

                        new AttackAnimation.Phase(0.5f, 0.45f, 0.52f, 0.74f, 0.9f, 5.48f,
                                InteractionHand.MAIN_HAND, biped.get().toolR, null)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.20f))
                                .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(2))
                )
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, false)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true)
        );

        HOLLOW_ONEHANDED_AUTO1 = builder.nextAccessor("biped/combat/hollow_onehanded_auto1", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.21F, 0.53F, 0.65F, 0.83F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.1F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.LONG)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_ONEHANDED_AUTO2 = builder.nextAccessor("biped/combat/hollow_onehanded_auto2", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.21F, 0.38F, 0.62F, 0.83F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(0.9F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));

        HOLLOW_ONEHANDED_AUTO3 = builder.nextAccessor("biped/combat/hollow_onehanded_auto3", (accessor) ->
                new BasicMultipleAttackAnimation(0.12F, 0.21F, 0.43F, 0.62F, 1.3F, null, biped.get().toolR, accessor, biped)
                        .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.2F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(15F))
                        .addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NONE)
                        .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(1.5F))
                        .addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, 1.1F)
                        .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, true));


        RAAAHHHHH = builder.nextAccessor("biped/skill/raaahhh", ac -> new LongHitAnimation(0.0f, ac, Armatures.BIPED)
                .addEvents(
                        AnimationEvent.InTimeEvent.create(
                                2.5f,

                                (e, s, p) -> {

                                    LivingEntity entity = e.getOriginal();

                                    entity.addEffect(
                                            new MobEffectInstance(
                                                    WOMPEffects.IMPREGNABILITY.get(),
                                                    400, 0, false, false, true
                                            )
                                    );
                                }, AnimationEvent.Side.SERVER
                        )
                )
                .addEvents(
                        AnimationEvent.InTimeEvent.create(1.0f, (e, s, p) ->
                                        e.getOriginal().level().playSound(
                                                null,
                                                e.getOriginal().blockPosition(),
                                                WOMPSounds.skeleton_banging.get(),
                                                SoundSource.PLAYERS,
                                                1.0F,
                                                1.0F
                                        )

                                , AnimationEvent.Side.SERVER),
                        AnimationEvent.InTimeEvent.create(2.5f, (e, s, p) ->
                                        e.getOriginal().level().playSound(
                                                null,
                                                e.getOriginal().blockPosition(),
                                                SoundEvents.BELL_RESONATE,
                                                SoundSource.PLAYERS,
                                                1.0F,
                                                1.3F
                                        )
                                , AnimationEvent.Side.SERVER),
                        AnimationEvent.InTimeEvent.create(2.4f, (e, s, p) ->
                                        e.getOriginal().level().playSound(
                                                null,
                                                e.getOriginal().blockPosition(),
                                                SoundEvents.RAVAGER_ROAR,
                                                SoundSource.PLAYERS,
                                                1.0F,
                                                1.5F
                                        )
                                , AnimationEvent.Side.SERVER)
                )
                .addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create(
                        (e, s, p) ->
                                e.getOriginal().addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 220, 4)), AnimationEvent.Side.SERVER
                ))
                .addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE,false)
                .addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT,true)
                .addState(EntityState.MOVEMENT_LOCKED,true)

        );
    }
}
