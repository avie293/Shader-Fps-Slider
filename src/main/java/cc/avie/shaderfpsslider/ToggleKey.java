package cc.avie.shaderfpsslider;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;

public final class ToggleKey {
	public static final KeyMapping KEY = new KeyMapping(
		"key.shader-fps-slider.toggle",
		InputConstants.KEY_MINUS,
		KeyMapping.Category.register(ShaderFpsSlider.id("main"))
	);

	private ToggleKey() {
	}

	public static void handle() {
		while (KEY.consumeClick()) {
			ShaderFpsConfig.toggle();
		}
	}
}
