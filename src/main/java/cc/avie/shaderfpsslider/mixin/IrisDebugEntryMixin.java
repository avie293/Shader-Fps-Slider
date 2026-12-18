package cc.avie.shaderfpsslider.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import cc.avie.shaderfpsslider.ShaderFpsConfig;

import net.irisshaders.iris.gui.debug.IrisDebugEntry;

import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.resources.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = IrisDebugEntry.class, remap = false)
public class IrisDebugEntryMixin {
	// Ordinal 2 is the "Color space" line.
	@WrapOperation(
		method = "display",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gui/components/debug/DebugScreenDisplayer;addToGroup(Lnet/minecraft/resources/Identifier;Ljava/lang/String;)V",
			ordinal = 2
		),
		require = 0
	)
	private void shader_fps_slider$addLimitLine(DebugScreenDisplayer displayer, Identifier group, String line,
			Operation<Void> original) {
		original.call(displayer, group, line);
		displayer.addToGroup(group, "[Iris] FPS limit: " + ShaderFpsConfig.debugText());
	}
}
