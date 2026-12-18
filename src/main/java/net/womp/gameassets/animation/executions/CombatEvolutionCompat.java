package net.womp.gameassets.animation.executions;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.shelmarow.combat_evolution.CombatEvolution;
import net.shelmarow.combat_evolution.api.event.RegisterCustomExecutionEvent;
import net.shelmarow.combat_evolution.execution.ExecutionTypeManager;
import reascer.wom.main.WeaponsOfMinecraft;
import yesman.epicfight.compat.ICompatModule;
import yesman.epicfight.world.capabilities.item.CapabilityItem;

public class CombatEvolutionCompat implements ICompatModule {

    public static void registerExecution(RegisterCustomExecutionEvent event) {
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("blackstar"), CapabilityItem.Styles.TWO_HAND,
                WOMPExecutionTypes.BLACKSTAR);

        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("nova"), CapabilityItem.Styles.TWO_HAND,
                WOMPExecutionTypes.NOVA_DUAL);

        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("evil_tachi"), CapabilityItem.Styles.TWO_HAND,
                WOMPExecutionTypes.EVIL_ODACHI);

        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("iron_greataxe"), CapabilityItem.Styles.OCHS,
                WOMPExecutionTypes.GREATAXE_DUAL);
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("golden_greataxe"), CapabilityItem.Styles.OCHS,
                WOMPExecutionTypes.GREATAXE_DUAL);
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("diamond_greataxe"), CapabilityItem.Styles.OCHS,
                WOMPExecutionTypes.GREATAXE_DUAL);
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("netherite_greataxe"), CapabilityItem.Styles.OCHS,
                WOMPExecutionTypes.GREATAXE_DUAL);

        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("iron_greataxe"), CapabilityItem.Styles.TWO_HAND,
                ExecutionTypeManager.COLOSSALSWORD_TYPE);
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("golden_greataxe"), CapabilityItem.Styles.TWO_HAND,
                ExecutionTypeManager.COLOSSALSWORD_TYPE);
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("diamond_greataxe"), CapabilityItem.Styles.TWO_HAND,
                ExecutionTypeManager.COLOSSALSWORD_TYPE);
        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("netherite_greataxe"), CapabilityItem.Styles.TWO_HAND,
                ExecutionTypeManager.COLOSSALSWORD_TYPE);

        event.registerExecutionByItem(WeaponsOfMinecraft.identifier("hollow_longsword"), CapabilityItem.Styles.ONE_HAND,
                ExecutionTypeManager.COLOSSALSWORD_TYPE);
    }

    @Override
    public void onModEventBus(IEventBus bus) {
        ModList.get().getModContainerById(CombatEvolution.MOD_ID)
                .map(ModContainer::getEventBus)
                .ifPresent(ceBus -> ceBus.addListener(CombatEvolutionCompat::registerExecution));
    }

    @Override
    public void onGameEventBus(IEventBus bus) {
        bus.addListener(ExecutionEffects::rememberTarget);
    }

    @Override
    public void onModEventBusClient(IEventBus bus) {}

    @Override
    public void onGameEventBusClient(IEventBus bus) {}
}
