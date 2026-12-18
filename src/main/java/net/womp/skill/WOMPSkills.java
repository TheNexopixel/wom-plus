package net.womp.skill;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.womp.WomPLUS;
import net.womp.gameasset.animation.WOMPAnimations;
import net.womp.skill.identity.devils_contract.DevilsContractSkill;
import net.womp.skill.weapon_innate.AstralAccelerationSkill;
import net.womp.skill.weapon_innate.EvilBeam;
import net.womp.skill.weapon_innate.EvilPunishment;
import net.womp.skill.weapon_innate.RAHHHHH;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.forgeevent.SkillBuildEvent;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillCategories;
import yesman.epicfight.skill.passive.PassiveSkill;
import yesman.epicfight.skill.weaponinnate.SimpleWeaponInnateSkill;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;

import java.util.Set;

@Mod.EventBusSubscriber(modid = WomPLUS.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class WOMPSkills {
    public static Skill EVIL_BEAAAAMMMM;
    public static Skill EVIL_PUNISHMENT;
    public static Skill COMET;
    public static Skill ASTRAL_ACCELERATION;
    public static Skill ANNIHILATE;
    public static Skill RAAAHHH;
    public static Skill DEVILS_CONTRACT;

    @SubscribeEvent
    public static void buildSkillEvent(SkillBuildEvent build){
        SkillBuildEvent.ModRegistryWorker modRegistry = build.createRegistryWorker(WomPLUS.MODID);

        DEVILS_CONTRACT = modRegistry.build("devils_contract", DevilsContractSkill::new,
                PassiveSkill.createPassiveBuilder()
                        .setCategory(SkillCategories.IDENTITY));


        WeaponInnateSkill evilbeam = modRegistry.build("evil_beam", EvilBeam::new, EvilBeam.createSimpleWeaponInnateBuilder()
                .setAnimations(WOMPAnimations.EVIL_ODACHI_BEAAAMMMM)
                .setCategory(SkillCategories.WEAPON_INNATE));
        evilbeam.newProperty()
                .addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier(2.5F))
                .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE))
                .addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG,Set.of(EpicFightDamageTypeTags.FINISHER))
                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(25.0F))
                .addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.adder(15.5F))
                .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT
                        .create())).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE));

        EVIL_BEAAAAMMMM = evilbeam;


        WeaponInnateSkill annihilate = modRegistry.build("annihilate", SimpleWeaponInnateSkill::new, SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder()
                .setAnimations(WOMPAnimations.ANNIHILATE)
                .setCategory(SkillCategories.WEAPON_INNATE));
        annihilate.newProperty()
                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(10.0F))
                .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT
                        .create())).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE));
        ANNIHILATE = annihilate;

        WeaponInnateSkill comet = modRegistry.build("comet", SimpleWeaponInnateSkill::new, SimpleWeaponInnateSkill.createSimpleWeaponInnateBuilder()
                .setAnimations(WOMPAnimations.COMET)
                .setCategory(SkillCategories.WEAPON_INNATE));
        comet.newProperty()
                .addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(20.0F))
                .addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT
                        .create())).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE));
        COMET = comet;

        RAAAHHH = modRegistry.build("rahhh", RAHHHHH::new,
                RAHHHHH.createWeaponInnateBuilder()
                        .setCategory(SkillCategories.WEAPON_INNATE)
        );
        EVIL_PUNISHMENT = modRegistry.build("evil_punishment", EvilPunishment::new,
                EvilPunishment.createWeaponInnateBuilder()
                        .setCategory(SkillCategories.WEAPON_INNATE)
        );
        ASTRAL_ACCELERATION = modRegistry.build("astral_acceleration", AstralAccelerationSkill::new,
                AstralAccelerationSkill.createWeaponInnateBuilder()
                        .setCategory(SkillCategories.WEAPON_INNATE)
        );
    }
}
