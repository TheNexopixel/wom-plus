package net.womp.gameasset.animation.executions;

import net.minecraft.world.phys.Vec3;
import net.shelmarow.combat_evolution.api.event.RegisterCustomExecutionEvent;
import net.shelmarow.combat_evolution.execution.ExecutionTypeManager;
import net.shelmarow.combat_evolution.gameassets.animation.ExecutionAttackAnimation;
import net.shelmarow.combat_evolution.gameassets.animation.ExecutionAttackAnimation.ExecutionPhase;
import net.shelmarow.combat_evolution.gameassets.animation.ExecutionHitAnimation;
import reascer.wom.main.WeaponsOfMinecraft;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.AnimationManager.AnimationBuilder;
import yesman.epicfight.api.animation.property.AnimationProperty.AttackPhaseProperty;
import yesman.epicfight.api.animation.property.AnimationProperty.StaticAnimationProperty;
import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.collider.MultiOBBCollider;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.world.capabilities.item.Style;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class WOMPExecution {
    private static final List<WOMPExecution> ALL = new ArrayList<>();

    private final AnimationAccessor<ExecutionAttackAnimation> execute;
    private final AnimationAccessor<ExecutionHitAnimation> executed;
    private final List<Weapon> weapons;
    private final double distance;
    private final int duration;

    private WOMPExecution(Builder builder, AnimationAccessor<ExecutionAttackAnimation> execute,
                          AnimationAccessor<ExecutionHitAnimation> executed) {
        this.execute = execute;
        this.executed = executed;
        this.weapons = List.copyOf(builder.weapons);
        this.distance = builder.distance;
        this.duration = builder.duration;
    }

    public static Builder create(String name) {
        return new Builder(name);
    }

    public static void registerAll(RegisterCustomExecutionEvent event) {
        for (WOMPExecution execution : ALL) {
            ExecutionTypeManager.Type type = new ExecutionTypeManager.Type(execution.execute, execution.executed,
                    new Vec3(execution.distance, 0.0D, 0.0D), 0.0F, execution.duration);
            for (Weapon weapon : execution.weapons) {
                event.registerExecutionByItem(WeaponsOfMinecraft.identifier(weapon.item()), weapon.style(), type);
            }
        }
    }

    public AnimationAccessor<ExecutionAttackAnimation> execute() {
        return this.execute;
    }

    public AnimationAccessor<ExecutionHitAnimation> executed() {
        return this.executed;
    }

    private record Weapon(String item, Style style) {}

    private record Hit(float start, float end, float damage, Consumer<ExecutionPhase> properties) {}

    public static final class Builder {
        private final String name;
        private final List<Hit> hits = new ArrayList<>();
        private final List<Weapon> weapons = new ArrayList<>();
        private Collider collider = new MultiOBBCollider(3, 1.25D, 1.5D, 1.5D, 0.0D, 1.5D, -1.5D);
        private Consumer<ExecutionAttackAnimation> properties = animation -> {};
        private float executedTransition = 0.0F;
        private double distance = 1.5D;
        private int duration = 100;

        private Builder(String name) {
            this.name = name;
        }

        public Builder weapon(Style style, String... items) {
            for (String item : items) this.weapons.add(new Weapon(item, style));
            return this;
        }

        public Builder distance(double distance) {
            this.distance = distance;
            return this;
        }

        public Builder duration(int ticks) {
            this.duration = ticks;
            return this;
        }

        public Builder collider(Collider collider) {
            this.collider = collider;
            return this;
        }

        public Builder executedTransition(float seconds) {
            this.executedTransition = seconds;
            return this;
        }

        public Builder hit(float start, float end, float damage) {
            return this.hit(start, end, damage, phase -> {});
        }

        public Builder hit(float start, float end, float damage, Consumer<ExecutionPhase> properties) {
            this.hits.add(new Hit(start, end, damage, properties));
            return this;
        }

        public Builder animation(Consumer<ExecutionAttackAnimation> properties) {
            this.properties = this.properties.andThen(properties);
            return this;
        }

        public WOMPExecution build(AnimationBuilder builder) {
            if (this.hits.isEmpty()) throw new IllegalStateException("Execution without hits: " + this.name);

            AnimationAccessor<ExecutionAttackAnimation> execute =
                    builder.nextAccessor("biped/execution/" + this.name + "_execute", accessor -> {
                        ExecutionAttackAnimation animation =
                                new ExecutionAttackAnimation(0.01F, accessor, Armatures.BIPED, this.createPhases());
                        animation.addProperty(StaticAnimationProperty.PLAY_SPEED_MODIFIER,
                                (self, patch, speed, prevElapsed, elapsed) -> 1.0F);
                        this.properties.accept(animation);
                        return animation;
                    });

            AnimationAccessor<ExecutionHitAnimation> executed =
                    builder.nextAccessor("biped/execution/" + this.name + "_executed", accessor -> {
                        ExecutionHitAnimation animation =
                                new ExecutionHitAnimation(this.executedTransition, accessor, Armatures.BIPED);
                        animation.addProperty(StaticAnimationProperty.PLAY_SPEED_MODIFIER,
                                (self, patch, speed, prevElapsed, elapsed) -> 0.8333333F);
                        return animation;
                    });

            WOMPExecution execution = new WOMPExecution(this, execute, executed);
            ALL.add(execution);
            return execution;
        }

        private ExecutionPhase[] createPhases() {
            ExecutionPhase[] phases = new ExecutionPhase[this.hits.size()];
            float phaseStart = 0.0F;

            for (int i = 0; i < phases.length; i++) {
                Hit hit = this.hits.get(i);
                boolean last = i == phases.length - 1;
                float phaseEnd = last ? 20.0F : (hit.end() + this.hits.get(i + 1).start()) * 0.5F;

                phases[i] = new ExecutionPhase(last, phaseStart, 0.0F, hit.start(), hit.end(), phaseEnd, phaseEnd,
                        Armatures.BIPED.get().rootJoint, this.collider);
                phases[i].addProperty(AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(hit.damage()));
                hit.properties().accept(phases[i]);
                phaseStart = phaseEnd;
            }
            return phases;
        }
    }
}