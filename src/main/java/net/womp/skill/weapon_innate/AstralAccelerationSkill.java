package net.womp.skill.weapon_innate;

import net.minecraft.network.FriendlyByteBuf;
import net.womp.gameasset.animation.WOMPAnimations;
import yesman.epicfight.skill.SkillBuilder;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;

public class AstralAccelerationSkill extends WeaponInnateSkill {

    public AstralAccelerationSkill(SkillBuilder<? extends WeaponInnateSkill> builder) {
        super(builder);
    }

    @Override
    public void executeOnServer(SkillContainer container, FriendlyByteBuf args) {
        super.executeOnServer(container, args);
        container.getExecutor().playAnimationSynchronized(WOMPAnimations.NOVA_ASTRAL_ACCELERATION,0.0f);
    }


}
