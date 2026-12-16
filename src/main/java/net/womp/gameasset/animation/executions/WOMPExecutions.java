package net.womp.gameasset.animation.executions;

import net.minecraft.sounds.SoundEvents;
import net.womp.api.animation.WingParticles;
import reascer.wom.particle.WOMParticles;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.property.AnimationProperty.ActionAnimationProperty;
import yesman.epicfight.api.animation.property.AnimationProperty.AttackAnimationProperty;
import yesman.epicfight.api.animation.property.AnimationProperty.AttackPhaseProperty;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.collider.MultiOBBCollider;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.world.capabilities.item.CapabilityItem.Styles;

public final class WOMPExecutions {
    public static WOMPExecution BLACKSTAR;
    public static WOMPExecution NOVA;
    public static WOMPExecution GREATAXE_DUAL;
    public static WOMPExecution EVIL_TACHI;

    private WOMPExecutions() {}

    public static void build(AnimationManager.AnimationBuilder builder) {
        BLACKSTAR = WOMPExecution.create("blackstar")
                .weapon(Styles.TWO_HAND, "blackstar")
                .distance(2.55D)
                .duration(100)
                .collider(new MultiOBBCollider(3, 4.25D, 1.5D, 2.5D, -2.0D, 1.5D, -2.0D))
                .hit(0.24F, 0.3F, 0.75F)
                .hit(1.3F, 1.4F, 2.15F)
                .hit(3.9F, 3.95F, 0.0F, phase -> phase
                        .addProperty(AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter(0.1F))
                        .addProperty(AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                        .addProperty(AttackPhaseProperty.HIT_SOUND, SoundEvents.EMPTY))
                .animation(animation -> animation
                        .addProperty(AttackAnimationProperty.FIXED_MOVE_DISTANCE, true))
                .build(builder);

        NOVA = WOMPExecution.create("nova_dual")
                .weapon(Styles.TWO_HAND, "nova")
                .distance(2.55D)
                .duration(70)
                .hit(0.58F, 0.62F, 0.9F, phase -> phase
                        .addProperty(AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL))
                .hit(1.55F, 1.6F, 2.5F, phase -> phase
                        .addProperty(AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()))
                .animation(animation -> animation
                        .addProperty(AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addEvents(ExecutionEffects.sound(0.35F, EpicFightSounds.CLASH, 0.8F, 1.8F)))
                .build(builder);

        GREATAXE_DUAL = WOMPExecution.create("greataxe_dual")
                .weapon(Styles.OCHS, "iron_greataxe", "golden_greataxe", "diamond_greataxe", "netherite_greataxe")
                .distance(1.65D)
                .duration(112)
                .executedTransition(0.1F)
                .hit(1.3F, 1.4F, 2.2F, phase -> phase
                        .addProperty(AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()))
                .hit(2.42F, 2.5F, 3.3F, phase -> phase
                        .addProperty(AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20.0F))
                        .addProperty(AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()))
                .hit(3.85F, 3.9F, 1.2F, phase -> phase
                        .addProperty(AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20.0F))
                        .addProperty(AttackPhaseProperty.HIT_SOUND, EpicFightSounds.EVISCERATE.get())
                        .addProperty(AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL))
                .build(builder);

        EVIL_TACHI = WOMPExecution.create("evil_odachi")
                .weapon(Styles.TWO_HAND, "evil_tachi")
                .distance(1.35D)
                .duration(128)
                .collider(new MultiOBBCollider(1, 2.0D, 7.5D, 9.5D, 0.0D, 3.5D, 1.5D))
                .hit(0.4F, 0.41F, 0.075F, phase -> phase
                        .addProperty(AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_HURT))
                .hit(3.02F, 3.05F, 8.325F, phase -> phase
                        .addProperty(AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                        .addProperty(AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK))
                .animation(animation -> animation
                        .addProperty(AttackAnimationProperty.MOVE_VERTICAL, true)
                        .addProperty(AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(ActionAnimationProperty.SYNC_CAMERA, true)
                        .addProperty(ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(1.0F, 6.1F))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOCKON_ROTATE, true)
                        .addEvents(
                                ExecutionEffects.sound(0.2F, () -> SoundEvents.WITHER_AMBIENT, 1.0F, 1.0F),
                                ExecutionEffects.sound(2.25F, EpicFightSounds.BUZZ, 1.0F, 0.7F),
                                ExecutionEffects.sound(3.01F, EpicFightSounds.LASER_BLAST, 1.0F, 0.8F),
                                ExecutionEffects.sound(6.2F, () -> SoundEvents.WITHER_SHOOT, 1.0F, 1.0F),
                                ExecutionEffects.shadowAura(0.27F, 6.1F),
                                ExecutionEffects.charge(2.2F, 2.95F),
                                ExecutionEffects.darkBeam(3.01F),
                                WingParticles.create(1.1F, 3.0F, 3.5F),
                                WingParticles.burst(3.0F)))
                .build(builder);
    }
}