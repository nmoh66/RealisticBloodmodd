/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package moh.realisticblood.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.api.distmarker.Dist;

import moh.realisticblood.client.particle.BloodParticleParticle;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class TaczRealisticbloodModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(TaczRealisticbloodModParticleTypes.BLOOD_PARTICLE.get(), BloodParticleParticle::provider);
	}
}