package moh.realisticblood.procedures;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import moh.realisticblood.network.TaczRealisticbloodModVariables;
import moh.realisticblood.init.TaczRealisticbloodModMobEffects;
import moh.realisticblood.init.TaczRealisticbloodModItems;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class MedkitLogicProcedure {
	@SubscribeEvent
	public static void onUseItemFinish(LivingEntityUseItemEvent.Finish event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TaczRealisticbloodModItems.MEDKIT.get()) {
			{
				entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.is_bleeding = false;
					capability.markSyncDirty();
				});
			}
			if (entity instanceof LivingEntity _entity)
				_entity.setHealth(10);
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(TaczRealisticbloodModItems.BANDAG.get()).copy();
				_setstack.setCount(1);
				ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
			}
			{
				entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.healing_progress = 0;
					capability.markSyncDirty();
				});
			}
			(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).shrink(1);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(TaczRealisticbloodModMobEffects.BLEEDING_EFFECT.get());
		}
	}
}