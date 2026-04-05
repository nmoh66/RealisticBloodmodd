package moh.realisticblood.potion;

import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import moh.realisticblood.procedures.BleedingEffectOnEffectActiveTickProcedure;

public class BleedingEffectMobEffect extends MobEffect {
	public BleedingEffectMobEffect() {
		super(MobEffectCategory.NEUTRAL, -13487566);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		BleedingEffectOnEffectActiveTickProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public void initializeClient(java.util.function.Consumer<IClientMobEffectExtensions> consumer) {
		consumer.accept(new IClientMobEffectExtensions() {
			@Override
			public boolean isVisibleInGui(MobEffectInstance effect) {
				return false;
			}
		});
	}
}