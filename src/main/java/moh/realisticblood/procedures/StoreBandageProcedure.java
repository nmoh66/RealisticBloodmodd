package moh.realisticblood.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import moh.realisticblood.network.TaczRealisticbloodModVariables;
import moh.realisticblood.init.TaczRealisticbloodModMenus;
import moh.realisticblood.init.TaczRealisticbloodModItems;

public class StoreBandageProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof TaczRealisticbloodModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY).getItem() == TaczRealisticbloodModItems.BANDAG.get()) {
			new ItemStack(TaczRealisticbloodModItems.BANDAG.get()).shrink(1);
			{
				entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.medkit_bandage_count = entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff + 1;
					capability.markSyncDirty();
				});
			}
		}
	}
}