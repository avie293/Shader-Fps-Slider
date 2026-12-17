package cc.avie.shaderfpsslider.mixin;

import cc.avie.shaderfpsslider.ToggleKey;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
	@Inject(method = "handleKeybinds", at = @At("HEAD"))
	private void shader_fps_slider$handleToggleKey(CallbackInfo ci) {
		ToggleKey.handle((Minecraft) (Object) this);
	}
}
