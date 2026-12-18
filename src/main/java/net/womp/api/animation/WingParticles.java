package net.womp.api.animation;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;


public final class WingParticles {
    private static final Vec3 SHOULDER = new Vec3(0.1D, 0.25D, 0.15D);
    private static final Vec3 ARM_FOLDED = new Vec3(0.3D, 0.5D, 0.35D);
    private static final double WING_SIZE = 1.3D;
    private static final double FEATHER_LENGTH = 1.3D;

    private static final Vec3 ARM_OPEN = new Vec3(0.9D, 0.8D, 0.25D);
    private static final Vec3[] FEATHERS_FOLDED = {
            new Vec3(0.15D, -0.7D, 0.3D),
            new Vec3(0.1D, -1.0D, 0.35D),
            new Vec3(0.05D, -1.2D, 0.35D),
            new Vec3(0.0D, -1.3D, 0.3D)
    };
    private static final Vec3[] FEATHERS_OPEN = {
            new Vec3(1.5D, 0.8D, 0.2D),
            new Vec3(1.7D, 0.1D, 0.25D),
            new Vec3(1.3D, -0.6D, 0.3D),
            new Vec3(0.7D, -1.1D, 0.3D)
    };

    private WingParticles() {}

    public static AnimationEvent.InPeriodEvent<?> create(float start, float end, float openTime) {
        return AnimationEvent.InPeriodEvent.create(start, end, (patch, animation, params) -> {
            AnimationPlayer player = patch.getAnimator().getPlayerFor(animation);
            if (player == null) return;
            spawn(patch, Armatures.BIPED.get().chest, player.getElapsedTime() - start, openTime,
                    ParticleTypes.SMOKE, 8, 0.02D, 0.0D);
        }, AnimationEvent.Side.CLIENT);
    }

    public static AnimationEvent.InTimeEvent<?> burst(float time) {
        return AnimationEvent.InTimeEvent.create(time, (patch, animation, params) ->
                spawn(patch, Armatures.BIPED.get().chest, 1.0F, 1.0F,
                        ParticleTypes.SMOKE, 50, 0.12D, 0.03D), AnimationEvent.Side.CLIENT);
    }

    public static void spawn(LivingEntityPatch<?> patch, Joint joint, float elapsed, float openTime,
                             ParticleOptions particle, int density, double spread, double speed) {
        LivingEntity entity = patch.getOriginal();
        RandomSource random = entity.getRandom();

        double size = WING_SIZE * entity.getBbHeight() / 1.8D;
        int count = Math.max(1, Mth.ceil(density * size));

        for (int i = 0; i < count; i++) {
            float partialTick = random.nextFloat();
            Vec3 anchor = JointTrack.getJoint(entity, joint, partialTick);
            if (anchor == null) return;

            float time = Math.max(0.0F, elapsed - (1.0F - partialTick) * 0.05F);
            double open = openProgress(time / openTime);
            double armSwing = swing(time - openTime);
            double featherSwing = swing(time - openTime - 0.15F) * 1.8D;

            for (int side = -1; side <= 1; side += 2) {
                Vec3 arm = rotate(ARM_FOLDED.lerp(ARM_OPEN, open), armSwing);
                Vec3 wrist = SHOULDER.add(arm);
                emit(entity, anchor, SHOULDER, arm, side, patch, partialTick, size, particle, spread, speed);

                for (int f = 0; f < FEATHERS_OPEN.length; f++) {
                    Vec3 feather = rotate(FEATHERS_FOLDED[f].lerp(FEATHERS_OPEN[f], open), featherSwing).scale(FEATHER_LENGTH);
                    emit(entity, anchor, wrist, feather, side, patch, partialTick, size, particle, spread, speed);
                }
            }
        }
    }

    private static double openProgress(float progress) {
        double t = Mth.clamp(progress, 0.0F, 1.0F) - 1.0D;
        return 1.0D + 2.7D * t * t * t + 1.7D * t * t;
    }

    private static double swing(float time) {
        return time <= 0.0F ? 0.0D : -0.35D * Math.sin(time * 5.0D) * Math.exp(-time * 1.2D);
    }

    private static Vec3 rotate(Vec3 vec, double angle) {
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        return new Vec3(vec.x * cos - vec.y * sin, vec.x * sin + vec.y * cos, vec.z);
    }

    private static void emit(LivingEntity entity, Vec3 anchor, Vec3 start, Vec3 bone, int side,
                             LivingEntityPatch<?> patch, float partialTick, double size,
                             ParticleOptions particle, double spread, double speed) {
        RandomSource random = entity.getRandom();
        Vec3 local = start.add(bone.scale(random.nextDouble())).scale(size);
        Vec3 pos = JointTrack.bodyToWorld(patch, new Vec3(local.x * side, local.y, local.z), partialTick).add(anchor);

        entity.level().addParticle(particle,
                pos.x + random.nextGaussian() * spread * size,
                pos.y + random.nextGaussian() * spread * size,
                pos.z + random.nextGaussian() * spread * size,
                random.nextGaussian() * speed,
                random.nextGaussian() * speed - random.nextDouble() * 0.05D,
                random.nextGaussian() * speed);
    }
}