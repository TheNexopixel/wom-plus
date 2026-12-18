package net.womp.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.womp.skill.identity.devils_contract.DevilsContractSkill;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "isInvertedHealAndHarm", at = @At("HEAD"), cancellable = true)
    private void womplus$devilsContract(CallbackInfoReturnable<Boolean> cir) {
        if (DevilsContractSkill.isBound((LivingEntity) (Object) this)) cir.setReturnValue(true);
    }
}