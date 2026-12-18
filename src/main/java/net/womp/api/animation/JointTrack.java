package net.womp.api.animation;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

public final class JointTrack {
    private static final Vec3f ZERO = new Vec3f(0.0F, 0.0F, 0.0F);

    private JointTrack() {}

    public static Vec3 getJointWithTranslation(LivingEntity ent, Vec3f translation, Joint joint, float partialTick) {
        if (ent == null || joint == null) return null;

        LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(ent, LivingEntityPatch.class);
        if (patch == null || patch.getArmature() == null || patch.getAnimator() == null) return null;

        OpenMatrix4f transform = new OpenMatrix4f(patch.getArmature()
                .getBoundTransformFor(patch.getAnimator().getPose(partialTick), joint));
        transform.translate(translation != null ? translation : ZERO);
        transform.mulFront(getBodyMatrix(patch, partialTick));

        return new Vec3(
                transform.m30 + Mth.lerp(partialTick, ent.xo, ent.getX()),
                transform.m31 + Mth.lerp(partialTick, ent.yo, ent.getY()),
                transform.m32 + Mth.lerp(partialTick, ent.zo, ent.getZ()));
    }

    public static Vec3 getJoint(LivingEntity ent, Joint joint, float partialTick) {
        return getJointWithTranslation(ent, ZERO, joint, partialTick);
    }

    public static Vec3 bodyToWorld(LivingEntityPatch<?> patch, Vec3 offset, float partialTick) {
        Vec3f result = OpenMatrix4f.transform3v(getBodyMatrix(patch, partialTick),
                new Vec3f((float) offset.x, (float) offset.y, (float) offset.z), null);
        return new Vec3(result.x, result.y, result.z);
    }

    private static OpenMatrix4f getBodyMatrix(LivingEntityPatch<?> patch, float partialTick) {
        return OpenMatrix4f.createRotatorDeg(180.0F, Vec3f.Y_AXIS).mulBack(patch.getModelMatrix(partialTick));
    }

    @Deprecated
    public static Vec3 getJointWithTranslation(LocalPlayer renderer, LivingEntity ent, Vec3f translation, Joint joint) {
        return getJointWithTranslation(ent, translation, joint, 1.0F);
    }
}