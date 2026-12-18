package net.womp.world;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetComponentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.womp.WOMPlus;
import net.womp.skill.WOMPSkills;
import yesman.epicfight.registry.entries.EpicFightDataComponentTypes;
import yesman.epicfight.registry.entries.EpicFightItems;
import yesman.epicfight.skill.Skill;

import java.util.List;

@EventBusSubscriber(modid = WOMPlus.MODID)
public final class WOMPSkillBookDrops {
    private record Drop(ResourceKey<LootTable> table, Holder<Skill> skill, float chance, float lootingBonus) {}

    private static final List<Drop> DROPS = List.of(
            new Drop(EntityType.WITHER_SKELETON.getDefaultLootTable(), WOMPSkills.DEVILS_CONTRACT, 0.02F, 0.01F),
            new Drop(EntityType.WITHER.getDefaultLootTable(), WOMPSkills.DEVILS_CONTRACT, 0.7F, 0.1F));

    private WOMPSkillBookDrops() {}

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        for (Drop drop : DROPS) {
            if (!drop.table().location().equals(event.getName())) continue;

            event.getTable().addPool(LootPool.lootPool()
                    .name(WOMPlus.MODID + ":" + drop.skill().unwrapKey().orElseThrow().location().getPath() + "_book")
                    .setRolls(ConstantValue.exactly(1.0F))
                    .add(LootItem.lootTableItem(EpicFightItems.SKILLBOOK.get())
                            .apply(SetComponentsFunction.setComponent(EpicFightDataComponentTypes.SKILL.get(), drop.skill())))
                    .when(LootItemKilledByPlayerCondition.killedByPlayer())
                    .when(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(event.getRegistries(), drop.chance(), drop.lootingBonus()))
                    .build());
        }
    }
}
