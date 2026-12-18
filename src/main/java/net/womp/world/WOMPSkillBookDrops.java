package net.womp.world;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetNbtFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithLootingCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.womp.WomPLUS;
import yesman.epicfight.world.item.EpicFightItems;

import java.util.List;
@SuppressWarnings("Deprecated")
@Mod.EventBusSubscriber(modid = WomPLUS.MODID)
public final class WOMPSkillBookDrops {
    private record Drop(ResourceLocation table, String skill, float chance, float lootingBonus) {}

    private static final List<Drop> DROPS = List.of(
            new Drop(EntityType.WITHER_SKELETON.getDefaultLootTable(), "womplus:devils_contract", 0.02F, 0.01F),
            new Drop(EntityType.WITHER.getDefaultLootTable(), "womplus:devils_contract", 0.7F, 0.1F));

    private WOMPSkillBookDrops() {}

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        for (Drop drop : DROPS) {
            if (!drop.table().equals(event.getName())) continue;

            CompoundTag tag = new CompoundTag();
            tag.putString("skill", drop.skill());

            event.getTable().addPool(LootPool.lootPool()
                    .name(WomPLUS.MODID + ":" + drop.skill().replace(':', '_') + "_book")
                    .setRolls(ConstantValue.exactly(1.0F))
                    .add(LootItem.lootTableItem(EpicFightItems.SKILLBOOK.get()).apply(SetNbtFunction.setTag(tag)))
                    .when(LootItemKilledByPlayerCondition.killedByPlayer())
                    .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(drop.chance(), drop.lootingBonus()))
                    .build());
        }
    }
}