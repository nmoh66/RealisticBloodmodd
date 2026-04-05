package moh.realisticblood.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import moh.realisticblood.network.TaczRealisticbloodModVariables;
import moh.realisticblood.init.TaczRealisticbloodModItems;

public class MedkitbarProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).is_bleeding == true
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TaczRealisticbloodModItems.MEDKIT.get()) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal(("Using Medkit..." + entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).healing_progress + "%")), true);
			{
				entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.healing_progress = entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).healing_progress + 1;
					capability.markSyncDirty();
				});
			}
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 5, 2, false, false));
			if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).healing_progress % 20 == 0) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.armor.equip_leather")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.armor.equip_leather")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
			}
		}
	}
}