/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package moh.realisticblood.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.Item;

import moh.realisticblood.item.MedkitItem;
import moh.realisticblood.item.MdoItem;
import moh.realisticblood.item.EMPTYSyringeItem;
import moh.realisticblood.item.BandagItem;
import moh.realisticblood.item.AdrenalineSHOTItem;
import moh.realisticblood.TaczRealisticbloodMod;

public class TaczRealisticbloodModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, TaczRealisticbloodMod.MODID);
	public static final RegistryObject<Item> MEDKIT;
	public static final RegistryObject<Item> BANDAG;
	public static final RegistryObject<Item> ADRENALINE_SHOT;
	public static final RegistryObject<Item> EMPTY_SYRINGE;
	public static final RegistryObject<Item> MDO;
	static {
		MEDKIT = REGISTRY.register("medkit", MedkitItem::new);
		BANDAG = REGISTRY.register("bandag", BandagItem::new);
		ADRENALINE_SHOT = REGISTRY.register("adrenaline_shot", AdrenalineSHOTItem::new);
		EMPTY_SYRINGE = REGISTRY.register("empty_syringe", EMPTYSyringeItem::new);
		MDO = REGISTRY.register("mdo", MdoItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}