package net.womp.skill.compat;

import com.hm.efn.gameasset.animations.EFNSkillAnimations;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.womp.gameasset.animation.WOMPAnimations;
import net.womp.world.capabilities.item.WOMPWeaponCategories;
import reascer.wom.gameasset.animations.weapons.AnimsBlackstar;
import reascer.wom.gameasset.animations.weapons.AnimsNova;
import reascer.wom.world.item.WOMItems;
import yesman.epicfight.api.client.forgeevent.WeaponCategoryIconRegisterEvent;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.compat.ICompatModule;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.skill.guard.GuardSkill;

import java.util.List;

public class NightfallCompat implements ICompatModule {


    public static void onEnhancedParry(SkillBuildEvent.ModRegistryWorker.SkillCreateEvent<GuardSkill.Builder> event) {
        if (event.getRegistryName().equals(ResourceLocation.fromNamespaceAndPath("efn", "efn_parry"))) {
            GuardSkill.Builder builder = event.getSkillBuilder();
            builder

                    .addGuardMotion(
                            WOMPWeaponCategories.EVIL_TACHI,
                            (i, p) -> WOMPAnimations.EVIL_ODACHI_GUARD_HIT
                    ).addGuardBreakMotion(WOMPWeaponCategories.EVIL_TACHI,
                            (i, p) -> WOMPAnimations.EVIL_ODACHI_NEUTRALIZED)

                    .addGuardMotion(
                            WOMPWeaponCategories.HOLLOW_LONGSWORD,
                            (i, p) -> Animations.LONGSWORD_GUARD_ACTIVE_HIT1
                    ).addGuardBreakMotion(WOMPWeaponCategories.HOLLOW_LONGSWORD,
                            (i, p) -> Animations.BIPED_COMMON_NEUTRALIZED)
                    .addGuardMotion(
                            WOMPWeaponCategories.WOM_GREATAXE,
                            (i, p) -> WOMPAnimations.GREATAXE_ONEHAND_GUARD_HIT
                    ).addGuardBreakMotion(WOMPWeaponCategories.WOM_GREATAXE,
                            (i, p) -> Animations.GREATSWORD_GUARD_BREAK)
                    .addGuardMotion(
                            WOMPWeaponCategories.NOVA,
                            (i, p) -> AnimsNova.NOVA_GUARD_HIT_1
                    ).addGuardBreakMotion(WOMPWeaponCategories.NOVA,
                            (i, p) -> Animations.BIPED_COMMON_NEUTRALIZED)
                    .addGuardMotion(
                            WOMPWeaponCategories.BLACKSTAR,
                            (i, p) -> WOMPAnimations.BLACKSTAR_GUARD_HIT
                    ).addGuardBreakMotion(WOMPWeaponCategories.BLACKSTAR,
                            (i, p) -> WOMPAnimations.BLACKSTAR_NEUTRALIZED)


                    .addAdvancedGuardMotion(WOMPWeaponCategories.EVIL_TACHI, ((capabilityItem, pp) ->
                    List.of(EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT1, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT2, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT3)))

                    .addAdvancedGuardMotion(WOMPWeaponCategories.HOLLOW_LONGSWORD, ((capabilityItem, pp) ->
                            List.of(EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT1, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT2, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT3)))

                    .addAdvancedGuardMotion(WOMPWeaponCategories.NOVA, ((capabilityItem, pp) ->
                            List.of(EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT1, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT2, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT3)))
                    .addAdvancedGuardMotion(WOMPWeaponCategories.BLACKSTAR, ((capabilityItem, pp) ->
                            List.of(EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT1, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT2, EFNSkillAnimations.EFN_GUARD_ACTIVE_HIT3)))


            ;



        }
    }

    @OnlyIn(Dist.CLIENT)
    public static void onIconCreate(WeaponCategoryIconRegisterEvent icon){

            icon.registerCategory(WOMPWeaponCategories.EVIL_TACHI, new ItemStack(WOMItems.EVIL_TACHI.get()));
        icon.registerCategory(WOMPWeaponCategories.HOLLOW_LONGSWORD, new ItemStack(WOMItems.HOLLOW_LONGSWORD.get()));

    }





    @Override
    public void onModEventBus(IEventBus eventBus) {
        eventBus.addGenericListener(GuardSkill.Builder.class,
                EventPriority.NORMAL,
                NightfallCompat::onEnhancedParry);
    }

    @Override
    public void onForgeEventBus(IEventBus eventBus) {

    }

    @Override
    public void onModEventBusClient(IEventBus eventBus) {
        eventBus.addListener(NightfallCompat::onIconCreate);
    }

    @Override
    public void onForgeEventBusClient(IEventBus eventBus) {

    }
}
