package net.womp.gameassets.animation.executions;

import net.minecraft.sounds.SoundEvents;
import net.shelmarow.combat_evolution.gameassets.animation.ExecutionAttackAnimation;
import net.shelmarow.combat_evolution.gameassets.animation.ExecutionAttackAnimation.ExecutionPhase;
import net.shelmarow.combat_evolution.gameassets.animation.ExecutionHitAnimation;
import net.womp.api.animation.WingParticles;
import reascer.wom.particle.WOMParticles;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.collider.MultiOBBCollider;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.registry.entries.EpicFightSounds;
import yesman.epicfight.registry.entries.EpicFightParticles;

public class WOMPExecutions {
    public static AnimationAccessor<ExecutionAttackAnimation> BLACKSTAR_EXECUTE;
    public static AnimationAccessor<ExecutionHitAnimation> BLACKSTAR_EXECUTED;

    public static AnimationAccessor<ExecutionAttackAnimation> NOVA_DUAL_EXECUTE;
    public static AnimationAccessor<ExecutionHitAnimation> NOVA_DUAL_EXECUTED;

    public static AnimationAccessor<ExecutionAttackAnimation> GREATAXE_DUAL_EXECUTE;
    public static AnimationAccessor<ExecutionHitAnimation> GREATAXE_DUAL_EXECUTED;

    public static AnimationAccessor<ExecutionAttackAnimation> EVIL_ODACHI_EXECUTE;
    public static AnimationAccessor<ExecutionHitAnimation> EVIL_ODACHI_EXECUTED;

    private static final Collider COLLIDER = new MultiOBBCollider(3, 1.25D, 1.5D, 1.5D, 0.0D, 1.5D, -1.5D);
    private static final Collider BLACKSTAR_COLLIDER = new MultiOBBCollider(3, 4.25D, 1.5D, 2.5D, -2.0D, 1.5D, -2.0D);
    private static final Collider EVIL_ODACHI_COLLIDER = new MultiOBBCollider(1, 2.0D, 7.5D, 9.5D, 0.0D, 3.5D, 1.5D);

    private static final AnimationProperty.PlaybackSpeedModifier SPEED_NORMAL = (self, patch, speed, prev, elapsed) -> 1.0F;
    private static final AnimationProperty.PlaybackSpeedModifier SPEED_SLOWED = (self, patch, speed, prev, elapsed) -> 0.8333333F;

    public static void build(AnimationManager.AnimationBuilder builder) {
        Joint root = Armatures.BIPED.get().rootJoint;

        BLACKSTAR_EXECUTE = builder.nextAccessor("biped/execution/blackstar_execute", accessor ->
                new ExecutionAttackAnimation(0.01F, accessor, Armatures.BIPED,
                        new ExecutionPhase(false, 0.0F, 0.0F, 0.24F, 0.3F, 0.8F, 0.8F, root, BLACKSTAR_COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.75F)),
                        new ExecutionPhase(false, 0.8F, 0.0F, 1.3F, 1.4F, 2.65F, 2.65F, root, BLACKSTAR_COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(2.15F)),
                        new ExecutionPhase(true, 2.65F, 0.0F, 3.9F, 3.95F, 20.0F, 20.0F, root, BLACKSTAR_COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter(0.1F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.EMPTY)
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.EMPTY))
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_NORMAL)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true));

        BLACKSTAR_EXECUTED = builder.nextAccessor("biped/execution/blackstar_executed", accessor ->
                new ExecutionHitAnimation(0.0F, accessor, Armatures.BIPED)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_SLOWED));

        NOVA_DUAL_EXECUTE = builder.nextAccessor("biped/execution/nova_dual_execute", accessor ->
                new ExecutionAttackAnimation(0.01F, accessor, Armatures.BIPED,
                        new ExecutionPhase(false, 0.0F, 0.0F, 0.58F, 0.62F, 1.08F, 1.08F, root, COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.9F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL),
                        new ExecutionPhase(true, 1.08F, 0.0F, 1.55F, 1.6F, 20.0F, 20.0F, root, COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(2.5F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()))
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_NORMAL)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, true)
                        .addEvents(ExecutionEffects.sound(0.35F, EpicFightSounds.CLASH, 0.8F, 1.8F)));

        NOVA_DUAL_EXECUTED = builder.nextAccessor("biped/execution/nova_dual_executed", accessor ->
                new ExecutionHitAnimation(0.0F, accessor, Armatures.BIPED)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_SLOWED));

        GREATAXE_DUAL_EXECUTE = builder.nextAccessor("biped/execution/greataxe_dual_execute", accessor ->
                new ExecutionAttackAnimation(0.01F, accessor, Armatures.BIPED,
                        new ExecutionPhase(false, 0.0F, 0.0F, 1.3F, 1.4F, 1.91F, 1.91F, root, COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(2.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()),
                        new ExecutionPhase(false, 1.91F, 0.0F, 2.42F, 2.5F, 3.18F, 3.18F, root, COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(3.3F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20.0F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_RUSH_FINISHER.get()),
                        new ExecutionPhase(true, 3.18F, 0.0F, 3.85F, 3.9F, 20.0F, 20.0F, root, COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(1.2F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20.0F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.EVISCERATE.get())
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.BLADE_RUSH_SKILL))
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_NORMAL));

        GREATAXE_DUAL_EXECUTED = builder.nextAccessor("biped/execution/greataxe_dual_executed", accessor ->
                new ExecutionHitAnimation(0.1F, accessor, Armatures.BIPED)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_SLOWED));

        EVIL_ODACHI_EXECUTE = builder.nextAccessor("biped/execution/evil_odachi_execute", accessor ->
                new ExecutionAttackAnimation(0.01F, accessor, Armatures.BIPED,
                        new ExecutionPhase(false, 0.0F, 0.0F, 0.4F, 0.41F, 2.8F, 2.8F, root, EVIL_ODACHI_COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(0.075F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_HURT),
                        new ExecutionPhase(true, 2.8F, 0.0F, 5.18F, 5.25F, 20.0F, 20.0F, root, EVIL_ODACHI_COLLIDER)
                                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(8.325F))
                                .addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT)
                                .addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, SoundEvents.WITHER_BREAK_BLOCK))
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_NORMAL)
                        .addProperty(AnimationProperty.AttackAnimationProperty.MOVE_VERTICAL, true)
                        .addProperty(AnimationProperty.AttackAnimationProperty.FIXED_HEAD_ROTATION, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.SYNC_CAMERA, true)
                        .addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, TimePairList.create(1.0F, 6.1F))
                        .addState(EntityState.TURNING_LOCKED, true)
                        .addState(EntityState.LOOK_TARGET, true)
                        .addEvents(
                                ExecutionEffects.sound(0.2F, () -> SoundEvents.WITHER_AMBIENT, 1.0F, 1.0F),
                                ExecutionEffects.sound(4.25F, EpicFightSounds.BUZZ, 1.0F, 0.7F),
                                ExecutionEffects.sound(5.17F, EpicFightSounds.LASER_BLAST, 1.0F, 0.8F),
                                ExecutionEffects.sound(7.08F, () -> SoundEvents.WITHER_SHOOT, 1.0F, 1.0F),
                                ExecutionEffects.shadowAura(0.27F, 6.1F),
                                ExecutionEffects.charge(3.83F, 5.2F),
                                ExecutionEffects.darkBeam(5.05F),
                                WingParticles.create(0.91F, 5.1F, 4.8F),
                                WingParticles.burst(5.17F)));

        EVIL_ODACHI_EXECUTED = builder.nextAccessor("biped/execution/evil_odachi_executed", accessor ->
                new ExecutionHitAnimation(0.0F, accessor, Armatures.BIPED)
                        .addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, SPEED_NORMAL));
    }
}