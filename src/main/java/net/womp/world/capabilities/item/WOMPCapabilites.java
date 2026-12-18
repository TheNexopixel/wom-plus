package net.womp.world.capabilities.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.womp.WomPLUS;
import net.womp.client.particle.WomPlusParticles;
import net.womp.gameasset.animation.WOMPAnimations;
import net.womp.gameasset.animation.WOMPCollider;
import net.womp.skill.WOMPSkills;
import reascer.wom.gameasset.WOMAnimations;
import reascer.wom.gameasset.WOMSkills;
import reascer.wom.gameasset.animations.weapons.AnimsBlackstar;
import reascer.wom.gameasset.animations.weapons.AnimsNova;
import reascer.wom.gameasset.animations.weapons.AnimsRuine;
import reascer.wom.gameasset.colliders.WOMWeaponColliders;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.forgeevent.WeaponCapabilityPresetRegistryEvent;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.gameasset.ColliderPreset;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCapability;

import java.util.function.Function;

@Mod.EventBusSubscriber(modid = WomPLUS.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class WOMPCapabilites {


    public static final Function<Item, CapabilityItem.Builder> EVIL_TACHI_REIFT = (item) ->
            WeaponCapability.builder()
                    .category(WOMPWeaponCategories.EVIL_TACHI)
                    .styleProvider((pp) -> CapabilityItem.Styles.TWO_HAND)
                    .collider(WOMPCollider.EVIL_TACHI)
                    .hitParticle(WomPlusParticles.randomSlashHitParticleTYPE.get())
                    .swingSound(EpicFightSounds.WHOOSH.get())
                    .hitSound(EpicFightSounds.BLADE_HIT.get())
                    .canBePlacedOffhand(false)
                    .passiveSkill(WOMSkills.EVIL_TACHI_PASSIVE)
                    .innateSkill(CapabilityItem.Styles.TWO_HAND, ip -> WOMPSkills.EVIL_PUNISHMENT)
                    .newStyleCombo(CapabilityItem.Styles.TWO_HAND,
                            WOMPAnimations.EVIL_TACHI_NEW_AUTO1,
                            WOMPAnimations.EVIL_TACHI_NEW_AUTO2,
                            WOMPAnimations.EVIL_TACHI_NEW_AUTO3,
                            WOMPAnimations.EVIL_TACHI_NEW_AUTO4,
                            WOMPAnimations.EVIL_TACHI_NEW_DASH,
                            WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH)


                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.IDLE, WOMPAnimations.EVIL_TACHI_NEW_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.WALK, WOMPAnimations.EVIL_ODACHI_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.SNEAK, WOMPAnimations.EVIL_ODACHI_SNEAK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.KNEEL, WOMPAnimations.EVIL_ODACHI_KNEEL)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.RUN, WOMPAnimations.EVIL_ODACHI_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK, WOMPAnimations.EVIL_ODACHI_GUARD);


    public static final Function<Item, CapabilityItem.Builder> EVIL_TACHI = (item) ->
            WeaponCapability.builder()
                    .category(WOMPWeaponCategories.EVIL_TACHI)
                    .styleProvider((pp) -> CapabilityItem.Styles.TWO_HAND)
                    .collider(WOMPCollider.EVIL_TACHI)
                    .hitParticle(WomPlusParticles.randomSlashHitParticleTYPE.get())
                    .swingSound(EpicFightSounds.WHOOSH.get())
                    .hitSound(EpicFightSounds.BLADE_HIT.get())
                    .canBePlacedOffhand(false)
                    .passiveSkill(WOMSkills.EVIL_TACHI_PASSIVE)
                    .innateSkill(CapabilityItem.Styles.TWO_HAND, ip -> WOMPSkills.EVIL_BEAAAAMMMM)
                    .newStyleCombo(CapabilityItem.Styles.TWO_HAND,
                            WOMPAnimations.EVIL_ODACHI_AUTO1,
                            WOMPAnimations.EVIL_ODACHI_AUTO2,
                            WOMPAnimations.EVIL_ODACHI_AUTO3,
                            WOMPAnimations.EVIL_ODACHI_AUTO4,
                            WOMPAnimations.EVIL_ODACHI_AUTO5,
                            WOMPAnimations.EVIL_ODACHI_DASH,
                            WOMPAnimations.EVIL_TACHI_NEW_AIRSLASH)


                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.IDLE, WOMPAnimations.EVIL_ODACHI_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.WALK, WOMPAnimations.EVIL_ODACHI_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.SNEAK, WOMPAnimations.EVIL_ODACHI_SNEAK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.KNEEL, WOMPAnimations.EVIL_ODACHI_KNEEL)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.RUN, WOMPAnimations.EVIL_ODACHI_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK, WOMPAnimations.EVIL_ODACHI_GUARD);

    // this was for test purposes

    public static final Function<Item, CapabilityItem.Builder> BLACKSTAR = (item) ->
            WeaponCapability.builder()
                    .category(WOMPWeaponCategories.BLACKSTAR)
                    .styleProvider((pp) -> CapabilityItem.Styles.TWO_HAND)
                    .collider(WOMPCollider.BLACKSTAR)
                  .swingSound(EpicFightSounds.WHOOSH_BIG.get())
                    .hitParticle(EpicFightParticles.HIT_BLUNT.get())
                    .hitSound(EpicFightSounds.BLUNT_HIT_HARD.get())
                    .passiveSkill(WOMSkills.UNBREAKABLE_PASSIVE)
                    .canBePlacedOffhand(false)
                    .innateSkill(CapabilityItem.Styles.TWO_HAND, ip -> WOMSkills.UNBREAKBLE)

                    .newStyleCombo(CapabilityItem.Styles.TWO_HAND,
                            AnimsBlackstar.BLACKSTAR_ATTACK_1,
                            AnimsBlackstar.BLACKSTAR_ATTACK_2,
                            AnimsBlackstar.BLACKSTAR_ATTACK_3,
                            AnimsBlackstar.BLACKSTAR_ATTACK_4,
                            AnimsBlackstar.BLACKSTAR_CHOCKNWAVE,
                            AnimsBlackstar.BLACKSTAR_GRAVITY)


                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.IDLE, AnimsBlackstar.BLACKSTAR_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.WALK, AnimsBlackstar.BLACKSTAR_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.RUN, AnimsBlackstar.BLACKSTAR_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK, WOMPAnimations.BLACKSTAR_GUARD);

    public static final Function<Item, CapabilityItem.Builder> NOVA = (item) ->
            WeaponCapability.builder()
                    .category(WOMPWeaponCategories.NOVA)
                    .weaponCombinationPredicator((entityPatch) -> EpicFightCapabilities.getItemStackCapability(entityPatch.getOriginal().getOffhandItem()).getWeaponCategory() == WOMPWeaponCategories.NOVA)
                    .styleProvider((pp) -> CapabilityItem.Styles.TWO_HAND)
                    .collider(WOMWeaponColliders.NOVA)
                    .styleProvider((pp) ->
                            pp.getHoldingItemCapability(InteractionHand.OFF_HAND).getWeaponCategory() == WOMPWeaponCategories.NOVA ? CapabilityItem.Styles.TWO_HAND : CapabilityItem.Styles.ONE_HAND)
                    .swingSound(EpicFightSounds.WHOOSH.get())
                    .hitParticle(EpicFightParticles.HIT_BLADE.get())
                    .hitSound(EpicFightSounds.BLADE_HIT.get())
                    .canBePlacedOffhand(true)
                    .innateSkill(CapabilityItem.Styles.ONE_HAND, ip -> WOMPSkills.ASTRAL_ACCELERATION)
                    .innateSkill(CapabilityItem.Styles.TWO_HAND, ip -> WOMSkills.FLASH_MUTILATION)

                    .newStyleCombo(CapabilityItem.Styles.ONE_HAND,
                            WOMPAnimations.NOVA_ONEHAND_AUTO1,
                            WOMPAnimations.NOVA_ONEHAND_AUTO2,
                            WOMPAnimations.NOVA_ONEHAND_AUTO3,
                            WOMPAnimations.NOVA_ONEHAND_AUTO4,
                            WOMPAnimations.NOVA_ONEHAND_DASH,
                            WOMPAnimations.NOVA_ONEHAND_AIRSLASH)


                    .newStyleCombo(CapabilityItem.Styles.TWO_HAND,
                            AnimsNova.NOVA_ATTACK_1,
                            AnimsNova.NOVA_ATTACK_2,
                            AnimsNova.NOVA_ATTACK_3,
                            AnimsNova.NOVA_ATTACK_4,
                            AnimsNova.NOVA_ATTACK_DASH,
                            AnimsNova.NOVA_ATTACK_AIRSLASH)

                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.IDLE, WOMPAnimations.NOVA_ONEHAND_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.WALK, AnimsBlackstar.BLACKSTAR_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.RUN, WOMAnimations.STAFF_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.BLOCK, AnimsRuine.RUINE_GUARD)

                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.IDLE, AnimsNova.NOVA_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.WALK, AnimsNova.NOVA_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.RUN, AnimsNova.NOVA_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK, AnimsNova.NOVA_GUARD_HOLD);

    public static final Function<Item, CapabilityItem.Builder> GREATAXE = (item) ->
            WeaponCapability.builder()
                    .category(WOMPWeaponCategories.WOM_GREATAXE)
                    .styleProvider((pp) -> CapabilityItem.Styles.TWO_HAND)
                    .weaponCombinationPredicator((entityPatch) -> EpicFightCapabilities.getItemStackCapability(entityPatch.getOriginal().getOffhandItem()).getWeaponCategory() == WOMPWeaponCategories.WOM_GREATAXE)
                    .collider(ColliderPreset.GREATSWORD)
                    .styleProvider((pp) ->
                            pp.getHoldingItemCapability(InteractionHand.OFF_HAND).getWeaponCategory() == WOMPWeaponCategories.WOM_GREATAXE ? CapabilityItem.Styles.OCHS : CapabilityItem.Styles.TWO_HAND)

                    .swingSound(EpicFightSounds.WHOOSH_BIG.get())
                    .hitParticle(EpicFightParticles.HIT_BLADE.get())
                    .hitSound(EpicFightSounds.BLADE_HIT.get())
                    .canBePlacedOffhand(true)
                    .innateSkill(CapabilityItem.Styles.OCHS, ip -> WOMPSkills.ANNIHILATE)
                    .innateSkill(CapabilityItem.Styles.TWO_HAND, ip -> WOMPSkills.COMET)

                    .newStyleCombo(CapabilityItem.Styles.OCHS,
                            WOMPAnimations.GREATAXE_DUAL_REIFT_AUTO1,
                            WOMPAnimations.GREATAXE_DUAL_REIFT_AUTO2,
                            WOMPAnimations.GREATAXE_DUAL_REIFT_AUTO3,
                            WOMPAnimations.GREATAXE_DUAL_REIFT_AUTO4,
                            WOMPAnimations.GREATAXE_DUAL_REIFT_DASH,
                            WOMPAnimations.GREATAXE_AIRSLASH)

                    .newStyleCombo(CapabilityItem.Styles.TWO_HAND,
                            WOMPAnimations.GREATAXE_ONEHAND_AUTO1,
                            WOMPAnimations.GREATAXE_ONEHAND_AUTO2,
                            WOMPAnimations.GREATAXE_ONEHAND_AUTO3,
                            WOMPAnimations.GREATAXE_ONEHAND_AUTO4,
                            WOMPAnimations.GREATAXE_ONEHAND_DASH,
                            WOMPAnimations.GREATAXE_ONEHAND_AIRSLASH_NEW)


                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.IDLE, WOMPAnimations.GREATAXE_ONEHAND_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.WALK, WOMPAnimations.GREATAXE_ONEHAND_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.RUN, WOMPAnimations.GREATAXE_ONEHAND_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK, WOMPAnimations.GREATAXE_ONEHAND_GUARD)

                    .livingMotionModifier(CapabilityItem.Styles.OCHS, LivingMotions.IDLE, WOMPAnimations.GREATAXE_DUAL_REIFT_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.OCHS, LivingMotions.BLOCK, Animations.SWORD_DUAL_GUARD)
                    .livingMotionModifier(CapabilityItem.Styles.OCHS, LivingMotions.WALK, WOMPAnimations.GREATAXE_DUAL_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.OCHS, LivingMotions.RUN, WOMPAnimations.GREATAXE_DUAL_RUN);

    public static final Function<Item, CapabilityItem.Builder> HOLLOW_LONGSWORD = (item) ->
            WeaponCapability.builder()
                    .category(WOMPWeaponCategories.HOLLOW_LONGSWORD)
                    .collider(WOMPCollider.HOLLOW_LONGSWORD)
                    .styleProvider((playerpatch) -> {
                        if (playerpatch.getHoldingItemCapability(InteractionHand.OFF_HAND).getWeaponCategory() == CapabilityItem.WeaponCategories.SHIELD) {
                            return CapabilityItem.Styles.ONE_HAND;
                        } else {
                        return CapabilityItem.Styles.TWO_HAND;
                    }})


                    .swingSound(EpicFightSounds.WHOOSH.get())
                    .hitParticle(EpicFightParticles.HIT_BLADE.get())

                    .hitSound(EpicFightSounds.BLADE_HIT.get())
                    .canBePlacedOffhand(false)
                    .innateSkill(CapabilityItem.Styles.ONE_HAND, ip -> WOMPSkills.RAAAHHH)
                    .weaponCombinationPredicator((entityPatch) -> EpicFightCapabilities.getItemStackCapability(entityPatch.getOriginal().getOffhandItem()).getWeaponCategory() == CapabilityItem.WeaponCategories.SHIELD)
                    .innateSkill(CapabilityItem.Styles.TWO_HAND, ip -> EpicFightSkills.SHARP_STAB)
                    .newStyleCombo(CapabilityItem.Styles.ONE_HAND,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_AUTO1,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_AUTO2,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_AUTO3,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_AUTO4,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_AUTO5,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_PHALANX,
                            WOMPAnimations.HOLLOW_GUARD_STANCE_AIRSLASH)

                    .newStyleCombo(CapabilityItem.Styles.TWO_HAND,

                            WOMPAnimations.HOLLOW_ONEHANDED_AUTO1,
                            WOMPAnimations.HOLLOW_ONEHANDED_AUTO2,
                            WOMPAnimations.HOLLOW_ONEHANDED_AUTO3,
                            Animations.LONGSWORD_DASH,
                            Animations.LONGSWORD_AIR_SLASH)


                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.IDLE, WOMPAnimations.HOLLOW_GUARD_STANCE_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.WALK, WOMPAnimations.HOLLOW_OCHS_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.RUN, WOMPAnimations.HOLLOW_OCHS_RUN)
                    .livingMotionModifier(CapabilityItem.Styles.ONE_HAND, LivingMotions.BLOCK, Animations.LONGSWORD_GUARD)
              //      .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK_SHIELD, Animations.BIPED_BLOCK)

                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.IDLE, WOMPAnimations.HOLLOW_ONEHANDED_IDLE)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.WALK, WOMPAnimations.HOLLOW_ONEHANDED_WALK)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.RUN, Animations.BIPED_RUN_LONGSWORD)
                    .livingMotionModifier(CapabilityItem.Styles.TWO_HAND, LivingMotions.BLOCK, Animations.LONGSWORD_GUARD);

    @SubscribeEvent
    public static void WeaponMovesetRegister(WeaponCapabilityPresetRegistryEvent event) {
        event.getTypeEntry().put(ResourceLocation.fromNamespaceAndPath(WomPLUS.MODID, "greataxe"), GREATAXE);
        event.getTypeEntry().put(ResourceLocation.fromNamespaceAndPath(WomPLUS.MODID, "blackstar"), BLACKSTAR);
        event.getTypeEntry().put(ResourceLocation.fromNamespaceAndPath(WomPLUS.MODID, "nova"), NOVA);
        event.getTypeEntry().put(ResourceLocation.fromNamespaceAndPath(WomPLUS.MODID, "evil_tachi_reift"), EVIL_TACHI_REIFT);
        event.getTypeEntry().put(ResourceLocation.fromNamespaceAndPath(WomPLUS.MODID, "hollow_longsword"), HOLLOW_LONGSWORD);
            event.getTypeEntry().put(ResourceLocation.fromNamespaceAndPath(WomPLUS.MODID, "evil_tachi"), EVIL_TACHI);
    }

}
