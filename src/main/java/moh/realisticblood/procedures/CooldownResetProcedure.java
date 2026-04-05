package moh.realisticblood.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.level.LevelAccessor;

import moh.realisticblood.network.TaczRealisticbloodModVariables;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class CooldownResetProcedure {
	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			execute(event, event.player.level());
		}
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (TaczRealisticbloodModVariables.WorldVariables.get(world).sound_cooldown > 0) {
			TaczRealisticbloodModVariables.WorldVariables.get(world).sound_cooldown = TaczRealisticbloodModVariables.WorldVariables.get(world).sound_cooldown - 1;
			TaczRealisticbloodModVariables.WorldVariables.get(world).markSyncDirty();
		}
	}
}