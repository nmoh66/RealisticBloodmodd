/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package moh.realisticblood.init;

import org.lwjgl.glfw.GLFW;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import moh.realisticblood.network.MedkitlkeyMessage;
import moh.realisticblood.TaczRealisticbloodMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class TaczRealisticbloodModKeyMappings {
	public static final KeyMapping MEDKITLKEY = new KeyMapping("key.tacz_realisticblood.medkitlkey", GLFW.GLFW_KEY_R, "key.categories.gameplay") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				TaczRealisticbloodMod.PACKET_HANDLER.sendToServer(new MedkitlkeyMessage(0, 0));
				MedkitlkeyMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(MEDKITLKEY);
	}

	@Mod.EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if (Minecraft.getInstance().screen == null) {
				MEDKITLKEY.consumeClick();
			}
		}
	}
}