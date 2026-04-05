package moh.realisticblood.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import moh.realisticblood.network.TaczRealisticbloodModVariables;

public class BleedingEffectOnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("bleedingTimer", (entity.getPersistentData().getDouble("bleedingTimer") + 1));
		if (entity.getPersistentData().getDouble("bleedingTimer") % 1200 == 0 && entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).is_bleeding == true) {
			entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.WITHER)), 1);
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("You are bleeding !"), true);
		}
	}
}