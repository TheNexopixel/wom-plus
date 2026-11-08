package net.womp.skill.weapon_innate;

import java.util.*;

import com.google.common.collect.Maps;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.InteractionHand;
import net.womp.gameasset.animation.WOMPAnimations;
import net.womp.skill.WOMPSkills;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillBuilder;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class EvilPunishment extends WeaponInnateSkill {
    private static final float STAMINA_COST = 6.0F;
    private final Map<SkillContainer, Mode> pendingMode = Collections.synchronizedMap(new WeakHashMap<>());
    private static final int ULTIMATE_STACK_COST = 4;

    private enum Mode { ULTIMATE, SPRINT, COMBO, DEFAULT }
    private static final UUID CONSUME_EVENT_UUID = UUID.fromString("e2b7c6a4-1f3d-4a58-9c70-6d4b8a2e5f13");
    private final Map<AnimationManager.AnimationAccessor<? extends StaticAnimation>,
            AnimationManager.AnimationAccessor<? extends AttackAnimation>> comboAnimation = Maps.newHashMap();

    public EvilPunishment(SkillBuilder<? extends WeaponInnateSkill> builder) {
        super(builder);
    }

    private static AssetAccessor<? extends DynamicAnimation> currentAnimation(PlayerPatch<?> patch) {
        return Objects.requireNonNull(patch.getAnimator().getPlayerFor(null)).getAnimation();
    }

    private boolean holdsThisInnate(PlayerPatch<?> patch) {
        return Objects.equals(
                patch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND)
                        .getInnateSkill(patch, patch.getValidItemInHand(InteractionHand.MAIN_HAND)),
                WOMPSkills.EVIL_PUNISHMENT);
    }

    private Mode resolveMode(SkillContainer container) {
        PlayerPatch<?> patch = container.getExecutor();
        boolean creative = patch.getOriginal().isCreative();

        if (patch.getOriginal().isShiftKeyDown()
                && (creative || container.getStack() >= ULTIMATE_STACK_COST)) {
            return Mode.ULTIMATE;
        }
        if (patch.getOriginal().isSprinting() && holdsThisInnate(patch)) {
            return Mode.SPRINT;
        }
        if (this.comboAnimation.containsKey(currentAnimation(patch))) {
            return Mode.COMBO;
        }
        return Mode.DEFAULT;
    }
    @Override
    public void onInitiate(SkillContainer container) {
        super.onInitiate(container);

        container.getExecutor().getEventListener().addEventListener(
                PlayerEventListener.EventType.SKILL_CONSUME_EVENT,
                CONSUME_EVENT_UUID,
                event -> {
                    if (event.getSkill() != this) return;
                    Mode mode = currentMode(container);
                    if (mode == Mode.SPRINT || mode == Mode.ULTIMATE) {
                        event.setAmount(0.0F);
                    }
                });
    }

    @Override
    public void onRemoved(SkillContainer container) {
        container.getExecutor().getEventListener().removeListener(
                PlayerEventListener.EventType.SKILL_CONSUME_EVENT, CONSUME_EVENT_UUID);
        super.onRemoved(container);
    }

    @Override
    public boolean canExecute(SkillContainer container) {
        Mode mode = resolveMode(container);
        this.pendingMode.put(container, mode);

        if (mode == Mode.SPRINT) {
            return container.getExecutor().getStamina() >= STAMINA_COST;
        }
        return super.canExecute(container);
    }

    @Override
    public boolean checkExecuteCondition(SkillContainer container) {
        PlayerPatch<?> patch = container.getExecutor();

        if (resolveMode(container) == Mode.ULTIMATE) {
            return patch.getEntityState().canUseSkill();
        }
        return this.comboAnimation.containsKey(currentAnimation(patch))
                && patch.getEntityState().canUseSkill()
                && patch.getEntityState().inaction();
    }

    @Override
    public void executeOnServer(SkillContainer container, FriendlyByteBuf args) {
        PlayerPatch<?> patch = container.getServerExecutor();
        boolean creative = patch.getOriginal().isCreative();

        switch (this.pendingMode.getOrDefault(container, resolveMode(container))) {
            case ULTIMATE -> {
                patch.playAnimationSynchronized(WOMPAnimations.EVIL_ODACHI_BURST, 0.0F);
                if (!creative) {
                    Skill.setSkillStackSynchronize(container,
                            Math.max(0, container.getStack() - ULTIMATE_STACK_COST));
                }
            }
            case SPRINT -> {
                if (!creative) {
                    patch.setStamina(patch.getStamina() - STAMINA_COST);
                }
                patch.playAnimationSynchronized(WOMPAnimations.EVIL_TACHI_NEW_BATTOJUTSO, 0.0F);
            }
            case COMBO -> {
                patch.playAnimationSynchronized(this.comboAnimation.get(currentAnimation(patch)), 0.0F);
                super.executeOnServer(container, args);
            }
            case DEFAULT -> super.executeOnServer(container, args);
        }
        this.pendingMode.remove(container);
    }

    @Override
    public WeaponInnateSkill registerPropertiesToAnimation() {
        this.comboAnimation.clear();

        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO1, WOMPAnimations.EVIL_TACHI_NEW_AUTO1_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO2, WOMPAnimations.EVIL_TACHI_NEW_AUTO2_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO3, WOMPAnimations.EVIL_TACHI_NEW_AUTO3_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AUTO4, WOMPAnimations.EVIL_TACHI_NEW_AUTO4_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH, WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH_SKILL, WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH_SKILL2);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_DASH, WOMPAnimations.EVIL_TACHI_NEW_DASH_SKILL);
        this.comboAnimation.put(WOMPAnimations.EVIL_TACHI_NEW_BATTOJUTSO, WOMPAnimations.EVIL_TACHI_NEW_BATTOJUTSO_SKILL);

        return this;
    }
    private Mode currentMode(SkillContainer container) {
        Mode mode = this.pendingMode.get(container);
        return mode != null ? mode : resolveMode(container);
    }
}