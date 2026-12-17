package cc.avie.shaderfpsslider;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class ToggleKey {
	public static final KeyMapping KEY = new KeyMapping(
		"key.shader-fps-slider.toggle",
		InputConstants.KEY_MINUS,
		KeyMapping.Category.register(ShaderFpsSlider.id("main"))
	);

	private ToggleKey() {
	}

	public static void handle(Minecraft minecraft) {
		while (KEY.consumeClick()) {
			int limit = ShaderFpsConfig.toggle();
			minecraft.gui.hud.setOverlayMessage(
				Component.translatable("shader-fps-slider.toggled", ShaderFpsConfig.format(limit)), false);
		}
	}
}
