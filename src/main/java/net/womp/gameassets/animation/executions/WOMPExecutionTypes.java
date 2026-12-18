package net.womp.gameassets.animation.executions;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.shelmarow.combat_evolution.execution.ExecutionTypeManager;
import net.shelmarow.combat_evolution.execution.ExecutionTypeManager.Type;
import net.womp.WOMPlus;

public class WOMPExecutionTypes {
    public static final Type BLACKSTAR =  ExecutionTypeManager.creatExecutionType(
            ResourceLocation.fromNamespaceAndPath(WOMPlus.MODID,"blackstar_type"),
            WOMPExecutions.BLACKSTAR_EXECUTE,
            WOMPExecutions.BLACKSTAR_EXECUTED,
            new Vec3(2.55D, 0.0D, 0.0D), 0.0F, 100);

    public static final Type NOVA_DUAL = ExecutionTypeManager.creatExecutionType(
            ResourceLocation.fromNamespaceAndPath(WOMPlus.MODID,"nova_dual_type"),
            WOMPExecutions.NOVA_DUAL_EXECUTE,
            WOMPExecutions.NOVA_DUAL_EXECUTED,
            new Vec3(2.55D, 0.0D, 0.0D), 0.0F, 70);

    public static final Type GREATAXE_DUAL =ExecutionTypeManager.creatExecutionType(
            ResourceLocation.fromNamespaceAndPath(WOMPlus.MODID,"greataxe_dual_type"),
            WOMPExecutions.GREATAXE_DUAL_EXECUTE,
            WOMPExecutions.GREATAXE_DUAL_EXECUTED,
            new Vec3(1.65D, 0.0D, 0.0D), 0.0F, 112);

    public static final Type EVIL_ODACHI = ExecutionTypeManager.creatExecutionType(
            ResourceLocation.fromNamespaceAndPath(WOMPlus.MODID,"evil_tachi_type"),
            WOMPExecutions.EVIL_ODACHI_EXECUTE,
            WOMPExecutions.EVIL_ODACHI_EXECUTED,
            new Vec3(1.35D, 0.0D, 0.0D), 0.0F, 140);
}