package net.womp.skill.weapon_innate;

import com.google.common.collect.Maps;
import net.minecraft.network.FriendlyByteBuf;
import net.womp.gameasset.animation.WOMPAnimations;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillBuilder;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.entity.eventlistener.SkillCastEvent;

import java.util.Map;

public class EvilPunishment extends WeaponInnateSkill {
    private static final float BATTOJUTSO_STAMINA_COST = 6.0F;
    private static final int BURST_STACK_COST = 4;

    private enum Mode { NONE, BURST, BATTOJUTSO, COMBO }

    private final Map<AnimationManager.AnimationAccessor<? extends StaticAnimation>,
            AnimationManager.AnimationAccessor<? extends AttackAnimation>> comboAnimation = Maps.newHashMap();

    public EvilPunishment(SkillBuilder<? extends WeaponInnateSkill> builder) {
        super(builder);
    }

    private AnimationManager.AnimationAccessor<? extends AttackAnimation> nextComboAnimation(PlayerPatch<?> patch) {
        AnimationPlayer player = patch.getAnimator().getPlayerFor(null);
        return player == null ? null : this.comboAnimation.get(player.getAnimation());
    }

    private Mode resolveMode(SkillContainer container) {
        PlayerPatch<?> patch = container.getExecutor();
        boolean creative = patch.getOriginal().isCreative();

        if (!patch.getEntityState().canUseSkill()) {
            return Mode.NONE;
        }
        if (patch.getOriginal().isShiftKeyDown() && (creative || container.getStack() >= BURST_STACK_COST)) {
            return Mode.BURST;
        }
        if (patch.getOriginal().isSprinting()) {
            return creative || patch.hasStamina(BATTOJUTSO_STAMINA_COST) ? Mode.BATTOJUTSO : Mode.NONE;
        }
        if (patch.getEntityState().inaction()
                && (creative || container.getStack() > 0)
                && this.nextComboAnimation(patch) != null) {
            return Mode.COMBO;
        }
        return Mode.NONE;
    }

    private boolean consume(SkillContainer container, Mode mode) {
        PlayerPatch<?> patch = container.getExecutor();

        if (patch.getOriginal().isCreative()) {
            return true;
        }
        return switch (mode) {
            case BURST -> {
                Skill.setSkillStackSynchronize(container, container.getStack() - BURST_STACK_COST);
                yield true;
            }
            case BATTOJUTSO -> patch.consumeForSkill(this, Resource.STAMINA, BATTOJUTSO_STAMINA_COST);
            case COMBO -> patch.consumeForSkill(this, Resource.WEAPON_CHARGE);
            case NONE -> false;
        };
    }

    @Override
    public boolean checkExecuteCondition(SkillContainer container) {
        return this.resolveMode(container) != Mode.NONE;
    }

    @Override
    public boolean resourcePredicate(PlayerPatch<?> patch, SkillCastEvent event) {
        return true;
    }

    @Override
    public void executeOnServer(SkillContainer container, FriendlyByteBuf args) {
        PlayerPatch<?> patch = container.getExecutor();
        Mode mode = this.resolveMode(container);

        AnimationManager.AnimationAccessor<? extends AttackAnimation> animation = switch (mode) {
            case BURST -> WOMPAnimations.EVIL_ODACHI_BURST;
            case BATTOJUTSO -> WOMPAnimations.EVIL_TACHI_NEW_BATTOJUTSO;
            case COMBO -> this.nextComboAnimation(patch);
            case NONE -> null;
        };

        if (animation == null || !this.consume(container, mode)) {
            return;
        }
        patch.playAnimationSynchronized(animation, 0.0F);
        super.executeOnServer(container, args);
    }

    @Override
    public WeaponInnateSkill registerPropertiesToAnimation() {
        this.comboAnimation.clear();

        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO1, WOMPAnimations.EVIL_TACHI_NEW_AUTO1_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO1_SKILL, WOMPAnimations.EVIL_TACHI_NEW_AUTO1_SKILL_B);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO2, WOMPAnimations.EVIL_TACHI_NEW_AUTO2_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO3, WOMPAnimations.EVIL_TACHI_NEW_AUTO3_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO4, WOMPAnimations.EVIL_TACHI_NEW_AUTO4_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH, WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH_SKILL, WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH_SKILL2);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_DASH, WOMPAnimations.EVIL_TACHI_NEW_DASH_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_BATTOJUTSO, WOMPAnimations.EVIL_TACHI_NEW_BATTOJUTSO_SKILL);

        return this;
    }
}