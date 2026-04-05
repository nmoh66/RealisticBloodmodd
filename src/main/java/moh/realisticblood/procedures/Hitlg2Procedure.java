package moh.realisticblood.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.TagKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import moh.realisticblood.network.TaczRealisticbloodModVariables;
import moh.realisticblood.init.TaczRealisticbloodModParticleTypes;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class Hitlg2Procedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingAttackEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
		execute(null, world, x, y, z, damagesource, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity) {
		if (damagesource == null || entity == null)
			return;
		{
			entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
				capability.ff = Mth.nextInt(RandomSource.create(), 1, 15);
				capability.markSyncDirty();
			});
		}
		if (damagesource.isIndirect() && !damagesource.is(TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("minecraft:is_fall"))) && TaczRealisticbloodModVariables.WorldVariables.get(world).sound_cooldown == 0
				&& (entity instanceof LivingEntity _livEnt ? _livEnt.getArmorValue() : 0) < 14) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (TaczRealisticbloodModParticleTypes.BLOOD_PARTICLE.get()), x, (y + 1.2), z, 14, 0.2, 0.2, 0.1, 1);
			TaczRealisticbloodModVariables.WorldVariables.get(world).sound_cooldown = 40;
			TaczRealisticbloodModVariables.WorldVariables.get(world).markSyncDirty();
			{
				entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.is_bleeding = true;
					capability.markSyncDirty();
				});
			}
			if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 1) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit1")), SoundSource.PLAYERS, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit1")), SoundSource.PLAYERS, 1, 1, false);
					}
				}
			} else {
				if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 2) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit2")), SoundSource.PLAYERS, 1,
									(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit2")), SoundSource.PLAYERS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
						}
					}
				} else {
					if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 3) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit3")), SoundSource.PLAYERS, 1,
										(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
							} else {
								_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit3")), SoundSource.PLAYERS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
							}
						}
					} else {
						if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 4) {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit4")), SoundSource.PLAYERS, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit4")), SoundSource.PLAYERS, 1, 1, false);
								}
							}
						} else {
							if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 5) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit5")), SoundSource.PLAYERS, 1,
												(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
									} else {
										_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit5")), SoundSource.PLAYERS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
									}
								}
							} else {
								if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 6) {
									if (world instanceof Level _level) {
										if (!_level.isClientSide()) {
											_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit6")), SoundSource.PLAYERS, 1,
													(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
										} else {
											_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit6")), SoundSource.PLAYERS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2),
													false);
										}
									}
								} else {
									if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 7) {
										if (world instanceof Level _level) {
											if (!_level.isClientSide()) {
												_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit8")), SoundSource.PLAYERS, 1,
														(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
											} else {
												_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit8")), SoundSource.PLAYERS, 1, (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2),
														false);
											}
										}
									} else {
										if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 8) {
											if (world instanceof Level _level) {
												if (!_level.isClientSide()) {
													_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit9")), SoundSource.PLAYERS, 1, 1);
												} else {
													_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:hit9")), SoundSource.PLAYERS, 1, 1, false);
												}
											}
										} else {
											if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 9) {
												if (world instanceof Level _level) {
													if (!_level.isClientSide()) {
														_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bhit10")), SoundSource.NEUTRAL, 1,
																(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
													} else {
														_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bhit10")), SoundSource.NEUTRAL, 1,
																(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
													}
												}
											} else {
												if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 10) {
													if (world instanceof Level _level) {
														if (!_level.isClientSide()) {
															_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bhit11")), SoundSource.PLAYERS, 1,
																	(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
														} else {
															_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bhit11")), SoundSource.PLAYERS, 1,
																	(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
														}
													}
												} else {
													if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 11) {
														if (world instanceof Level _level) {
															if (!_level.isClientSide()) {
																_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bhit12")), SoundSource.PLAYERS, 1,
																		(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
															} else {
																_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:bhit12")), SoundSource.PLAYERS, 1,
																		(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
															}
														}
													} else {
														if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 12) {
															if (world instanceof Level _level) {
																if (!_level.isClientSide()) {
																	_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:us14")), SoundSource.PLAYERS, 1,
																			(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
																} else {
																	_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:us14")), SoundSource.PLAYERS, 1,
																			(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
																}
															}
														} else {
															if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 13) {
																if (world instanceof Level _level) {
																	if (!_level.isClientSide()) {
																		_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:us15")), SoundSource.PLAYERS, 1,
																				(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
																	} else {
																		_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:us15")), SoundSource.PLAYERS, 1,
																				(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
																	}
																}
															} else {
																if (entity.getCapability(TaczRealisticbloodModVariables.PLAYER_VARIABLES).orElseGet(TaczRealisticbloodModVariables.PlayerVariables::new).ff == 14) {
																	if (world instanceof Level _level) {
																		if (!_level.isClientSide()) {
																			_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:us16")), SoundSource.PLAYERS, 1,
																					(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
																		} else {
																			_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("tacz_realisticblood:us16")), SoundSource.PLAYERS, 1,
																					(float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
																		}
																	}
																}
															}
														}
													}
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
	}
}