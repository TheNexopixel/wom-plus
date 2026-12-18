package net.womp.world.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.womp.WOMPlus;
import net.womp.skill.WOMPSkills;
import reascer.wom.world.item.WOMItems;
import yesman.epicfight.registry.entries.EpicFightItems;
import yesman.epicfight.world.item.SkillBookItem;

import java.util.function.Supplier;

public class WOMPCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WOMPlus.MODID);

    public static final Supplier<CreativeModeTab> WOMPLUS = CREATIVE_MODE_TABS.register("womplus", () -> CreativeModeTab.builder().icon(() -> new ItemStack(WOMItems.EVIL_TACHI.get()))
            .title(Component.translatable("creativetab.womplus"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(WOMItems.EVIL_TACHI.get());
                output.accept(WOMItems.NETHERITE_GREATAXE.get());
                output.accept(WOMItems.DIAMOND_GREATAXE.get());
                output.accept(WOMItems.GOLDEN_GREATAXE.get());
                output.accept(WOMItems.IRON_GREATAXE.get());
                output.accept(WOMItems.HOLLOW_LONGSWORD.get());

                ItemStack devilsContractBook = new ItemStack(EpicFightItems.SKILLBOOK.get());
                SkillBookItem.setContainingSkill(WOMPSkills.DEVILS_CONTRACT, devilsContractBook);
                output.accept(devilsContractBook);
            })
            .build());
}
