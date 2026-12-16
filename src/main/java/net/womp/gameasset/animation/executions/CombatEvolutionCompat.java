package net.womp.gameasset.animation.executions;

import net.minecraftforge.eventbus.api.IEventBus;
import net.shelmarow.combat_evolution.api.event.RegisterCustomExecutionEvent;
import net.shelmarow.combat_evolution.execution.ExecutionTypeManager;
import reascer.wom.main.WeaponsOfMinecraft;
import yesman.epicfight.compat.ICompatModule;
import yesman.epicfight.world.capabilities.item.CapabilityItem.Styles;
import yesman.epicfight.world.capabilities.item.Style;

public class CombatEvolutionCompat implements ICompatModule {

    public static void registerExecution(RegisterCustomExecutionEvent event) {
        WOMPExecution.registerAll(event);

        useDefault(event, ExecutionTypeManager.COLOSSALSWORD_TYPE, Styles.TWO_HAND,
                "iron_greataxe", "golden_greataxe", "diamond_greataxe", "netherite_greataxe");
        useDefault(event, ExecutionTypeManager.COLOSSALSWORD_TYPE, Styles.ONE_HAND, "hollow_longsword");
    }

    private static void useDefault(RegisterCustomExecutionEvent event, ExecutionTypeManager.Type type,
                                   Style style, String... items) {
        for (String item : items) {
            event.registerExecutionByItem(WeaponsOfMinecraft.identifier(item), style, type);
        }
    }

    @Override
    public void onModEventBus(IEventBus bus) {
        bus.addListener(CombatEvolutionCompat::registerExecution);
    }

    @Override
    public void onForgeEventBus(IEventBus bus) {}

    @Override
    public void onModEventBusClient(IEventBus bus) {}

    @Override
    public void onForgeEventBusClient(IEventBus bus) {}
}