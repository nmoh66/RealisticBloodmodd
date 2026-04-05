/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package moh.realisticblood.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import moh.realisticblood.potion.BleedingEffectMobEffect;
import moh.realisticblood.TaczRealisticbloodMod;

public class TaczRealisticbloodModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, TaczRealisticbloodMod.MODID);
	public static final RegistryObject<MobEffect> BLEEDING_EFFECT = REGISTRY.register("bleeding_effect", () -> new BleedingEffectMobEffect());
}