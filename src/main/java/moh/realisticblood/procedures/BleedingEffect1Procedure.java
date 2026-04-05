package moh.realisticblood.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import moh.realisticblood.network.TaczRealisticbloodModVariables;
import moh.realisticblood.init.TaczRealisticbloodModParticleTypes;
import moh.realisticblood.init.TaczRealisticbloodModMobEffects;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class BleedingEffect1Procedure {
	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).is_bleeding == true) {
			{
				entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.bleeding_timer = entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).bleeding_timer + 1;
					capability.markSyncDirty();
				});
			}
			if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).bleeding_timer >= 40) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (TaczRealisticbloodModParticleTypes.BLOOD_PARTICLE.get()), x, (y + 1.2), z, 20, 0.1, 0.1, 0.1, 0.1);
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(TaczRealisticbloodModMobEffects.BLEEDING_EFFECT.get(), 60, 1, false, false));
				if (Math.random() < 0.2) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl1")), SoundSource.NEUTRAL, (float) 0.2,
									(float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3));
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl1")), SoundSource.NEUTRAL, (float) 0.2, (float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3), false);
						}
					}
				} else {
					if (Math.random() < 0.4) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl2")), SoundSource.NEUTRAL, (float) 0.1,
										(float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3));
							} else {
								_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl2")), SoundSource.NEUTRAL, (float) 0.1, (float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3), false);
							}
						}
					} else {
						if (Math.random() < 0.7) {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl3")), SoundSource.NEUTRAL, (float) 0.1,
											(float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3));
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl3")), SoundSource.NEUTRAL, (float) 0.1, (float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3),
											false);
								}
							}
						} else {
							if (Math.random() < 0.8) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl4")), SoundSource.NEUTRAL, (float) 0.1,
												(float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3));
									} else {
										_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl4")), SoundSource.NEUTRAL, (float) 0.1, (float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3),
												false);
									}
								}
							} else {
								if (Math.random() < 1) {
									if (world instanceof Level _level) {
										if (!_level.isClientSide()) {
											_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl5")), SoundSource.NEUTRAL, (float) 0.1,
													(float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3));
										} else {
											_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bl5")), SoundSource.NEUTRAL, (float) 0.1,
													(float) Mth.nextDouble(RandomSource.create(), 0.4, 1.3), false);
										}
									}
								}
							}
						}
					}
					{
						entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
							capability.bleeding_timer = 0;
							capability.markSyncDirty();
						});
					}
				}
			}
		}
	}
}