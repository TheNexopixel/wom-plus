package net.womp.skill.identity.devils_contract;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.womp.api.animation.JointTrack;
import net.womp.skill.WOMPSkills;
import reascer.wom.animation.dodges.CancelableDodgeAnimation;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DodgeAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.world.capabilities.entitypatch.EntityDecorations;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;

@OnlyIn(Dist.CLIENT)
public final class DevilsContractAura implements EntityDecorations.ParticleGenerator {
    private static final float SPAWN_CHANCE = 0.5F;
    private static final double SPREAD = 0.06D;
    private static final double DRIFT = 0.012D;
    private static final double MIN_FALL = 0.01D;
    private static final double MAX_FALL = 0.05D;
    private static final int BURST_PER_TICK = 5;
    private static final double BURST_SPREAD = 0.1D;
    private static final double BURST_SPEED = 0.07D;
    private static final double VIEW_DISTANCE_SQR = 40.0D * 40.0D;

    private final PlayerPatch<?> patch;

    public DevilsContractAura(PlayerPatch<?> patch) {
        this.patch = patch;
    }

    @Override
    public boolean generateParticles() {
        if (this.shouldRemove()) return true;
        this.spawn();
        return false;
    }

    private void spawn() {
        Player player = this.patch.getOriginal();
        if (!player.isAlive() || !isVisible(player)) return;

        RandomSource random = player.getRandom();
        if (this.isFighting()) {
            int count = Math.max(1, BURST_PER_TICK / densityDivisor());
            for (int i = 0; i < count; i++) burst(player, random);
            return;
        }
        if (random.nextFloat() >= SPAWN_CHANCE / densityDivisor()) return;

        Vec3 pos = pointOnBody(player, random);
        if (pos == null) return;
        player.level().addParticle(ParticleTypes.SMOKE,
                pos.x + random.nextGaussian() * SPREAD,
                pos.y + random.nextGaussian() * SPREAD,
                pos.z + random.nextGaussian() * SPREAD,
                random.nextGaussian() * DRIFT,
                -(MIN_FALL + random.nextDouble() * (MAX_FALL - MIN_FALL)),
                random.nextGaussian() * DRIFT);
    }

    private boolean isFighting() {
        AnimationPlayer animationPlayer = this.patch.getAnimator().getPlayerFor(null);
        if (animationPlayer == null || animationPlayer.getRealAnimation() == null) return false;
        StaticAnimation animation = animationPlayer.getRealAnimation().get();
        return animation instanceof AttackAnimation || animation instanceof DodgeAnimation
                || animation instanceof CancelableDodgeAnimation;
    }

    private static void burst(Player player, RandomSource random) {
        Vec3 pos = pointOnBody(player, random);
        if (pos == null) return;
        player.level().addParticle(ParticleTypes.SMOKE,
                pos.x + random.nextGaussian() * BURST_SPREAD,
                pos.y + random.nextGaussian() * BURST_SPREAD,
                pos.z + random.nextGaussian() * BURST_SPREAD,
                random.nextGaussian() * BURST_SPEED,
                random.nextGaussian() * BURST_SPEED - random.nextDouble() * 0.03D,
                random.nextGaussian() * BURST_SPEED);
    }

    private static Vec3 pointOnBody(Player player, RandomSource random) {
        Joint[] bone = bone(player, random);
        Vec3 start = JointTrack.getJoint(player, bone[0], random.nextFloat());
        Vec3 end = JointTrack.getJoint(player, bone[1], random.nextFloat());
        return start == null || end == null ? null : start.lerp(end, random.nextDouble());
    }

    private boolean shouldRemove() {
        return this.patch.getSkill(WOMPSkills.DEVILS_CONTRACT.get()) == null || this.patch.getOriginal().isRemoved();
    }

    private static Joint[] bone(Player player, RandomSource random) {
        HumanoidArmature biped = Armatures.BIPED.get();
        Minecraft minecraft = Minecraft.getInstance();
        boolean firstPerson = player == minecraft.getCameraEntity() && minecraft.options.getCameraType().isFirstPerson();
        Joint[][] bones = firstPerson
                ? new Joint[][] {{biped.thighL, biped.legL}, {biped.thighR, biped.legR}}
                : new Joint[][] {
                {biped.torso, biped.chest}, {biped.chest, biped.head},
                {biped.chest, biped.armL}, {biped.chest, biped.armR},
                {biped.armL, biped.handL}, {biped.armR, biped.handR},
                {biped.torso, biped.thighL}, {biped.torso, biped.thighR},
                {biped.thighL, biped.legL}, {biped.thighR, biped.legR}};
        return bones[random.nextInt(bones.length)];
    }

    private static int densityDivisor() {
        return switch (Minecraft.getInstance().options.particles().get()) {
            case ALL -> 1;
            case DECREASED -> 2;
            case MINIMAL -> 4;
        };
    }

    private static boolean isVisible(Player player) {
        Entity camera = Minecraft.getInstance().getCameraEntity();
        return !player.isInvisible() && camera != null && player.distanceToSqr(camera) <= VIEW_DISTANCE_SQR;
    }
}