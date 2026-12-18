package net.womp.gameassets.animation.executions;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.shelmarow.combat_evolution.api.event.OnExecutionStartEvent;
import net.womp.api.animation.JointTrack;
import reascer.wom.particle.WOMParticles;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.model.armature.HumanoidArmature;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Supplier;

public final class ExecutionEffects {
    private static final Vec3f BEAM_ORIGIN = new Vec3f(0.0F, 0.0F, 0.3F);
    private static final double BEAM_START_DISTANCE = 1.2D;
    private static final Map<LivingEntity, WeakReference<LivingEntity>> TARGETS = new WeakHashMap<>();

    private ExecutionEffects() {}

    public static AnimationEvent.InTimeEvent<?> sound(float time, Supplier<SoundEvent> sound, float volume, float pitch) {
        return AnimationEvent.InTimeEvent.create(time, (patch, animation, params) -> {
            LivingEntity entity = patch.getOriginal();
            entity.level().playSound(null, entity.blockPosition(), sound.get(), SoundSource.PLAYERS, volume, pitch);
        }, AnimationEvent.Side.SERVER);
    }

    public static AnimationEvent.InPeriodEvent<?> shadowAura(float start, float end) {
        return AnimationEvent.InPeriodEvent.create(start, end, (patch, animation, params) -> {
            LivingEntity entity = patch.getOriginal();
            HumanoidArmature biped = Armatures.BIPED.get();
            smokeBetween(entity, biped.armL, biped.handL);
            smokeBetween(entity, biped.armR, biped.handR);
            smokeBetween(entity, biped.thighL, biped.legL);
            smokeBetween(entity, biped.thighR, biped.legR);
            smokeBetween(entity, biped.torso, biped.head);
        }, AnimationEvent.Side.CLIENT);
    }

    public static AnimationEvent.InPeriodEvent<?> charge(float start, float end) {
        return AnimationEvent.InPeriodEvent.create(start, end, (patch, animation, params) -> {
            LivingEntity entity = patch.getOriginal();
            Vec3 center = JointTrack.getJointWithTranslation(entity, BEAM_ORIGIN, Armatures.BIPED.get().chest, 1.0F);
            if (center == null) return;

            RandomSource random = entity.getRandom();
            for (int i = 0; i < 10; i++) {
                Vec3 offset = new Vec3(random.nextGaussian(), random.nextGaussian(), random.nextGaussian())
                        .normalize().scale(1.2D + random.nextDouble() * 0.6D);
                Vec3 pos = center.add(offset);
                entity.level().addParticle(ParticleTypes.SMOKE, pos.x, pos.y, pos.z,
                        -offset.x * 0.1D, -offset.y * 0.1D, -offset.z * 0.1D);
            }
        }, AnimationEvent.Side.CLIENT);
    }

    public static void rememberTarget(OnExecutionStartEvent event) {
        TARGETS.put(event.getExecutor().getOriginal(), new WeakReference<>(event.getTarget().getOriginal()));
    }

    public static AnimationEvent.InTimeEvent<?> darkBeam(float time) {
        return AnimationEvent.InTimeEvent.create(time, (patch, animation, params) -> {
            LivingEntity entity = patch.getOriginal();
            if (!(entity.level() instanceof ServerLevel level)) return;

            Vec3 chest = JointTrack.getJointWithTranslation(entity, BEAM_ORIGIN, Armatures.BIPED.get().chest, 1.0F);
            if (chest == null) return;

            WeakReference<LivingEntity> reference = TARGETS.remove(entity);
            LivingEntity target = reference == null ? null : reference.get();
            Vec3 to = target != null && target.level() == level
                    ? target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D)
                    : chest.add(JointTrack.bodyToWorld(patch, new Vec3(0.0D, -0.7D, -1.0D), 1.0F).scale(4.0D));

            Vec3 beam = to.subtract(chest);
            Vec3 from = chest.add(beam.normalize().scale(Math.min(BEAM_START_DISTANCE, beam.length() * 0.5D)));

            level.sendParticles(WOMParticles.BLACK_RAY.get(), from.x, from.y, from.z, 0, to.x, to.y, to.z, 1.0D);
            ring(level, from, to, 0.1D, 3.0D, 0.16D, 110);
            ring(level, from, to, 0.35D, 2.0D, 0.1D, 80);
            ring(level, from, to, 0.6D, 1.1D, 0.06D, 50);
        }, AnimationEvent.Side.SERVER);
    }

    private static void ring(ServerLevel level, Vec3 from, Vec3 to, double position, double radius, double speed, int count) {
        Vec3 beam = to.subtract(from);
        Vec3 axis = beam.normalize();
        Vec3 side = axis.cross(Math.abs(axis.y) > 0.99D ? new Vec3(1.0D, 0.0D, 0.0D) : new Vec3(0.0D, 1.0D, 0.0D)).normalize();
        Vec3 up = side.cross(axis);
        Vec3 center = from.add(beam.scale(position));
        ParticleOptions particle = ParticleTypes.LARGE_SMOKE;

        for (int i = 0; i < count; i++) {
            double angle = Mth.TWO_PI * i / count;
            Vec3 outward = side.scale(Math.cos(angle)).add(up.scale(Math.sin(angle)));
            Vec3 pos = center.add(outward.scale(radius));
            level.sendParticles(particle, pos.x, pos.y, pos.z, 0, outward.x, outward.y, outward.z, speed);
        }
    }

    private static void smokeBetween(LivingEntity entity, Joint from, Joint to) {
        RandomSource random = entity.getRandom();
        float partialTick = random.nextFloat();
        Vec3 start = JointTrack.getJoint(entity, from, partialTick);
        Vec3 end = JointTrack.getJoint(entity, to, partialTick);
        if (start == null || end == null) return;

        Vec3 pos = start.lerp(end, random.nextDouble());
        entity.level().addParticle(ParticleTypes.SMOKE,
                pos.x + random.nextGaussian() * 0.06D,
                pos.y + random.nextGaussian() * 0.06D,
                pos.z + random.nextGaussian() * 0.06D,
                0.0D, 0.01D, 0.0D);
    }
}