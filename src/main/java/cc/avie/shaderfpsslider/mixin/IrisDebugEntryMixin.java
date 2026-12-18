package cc.avie.shaderfpsslider.mixin;

import java.util.function.Consumer;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import cc.avie.shaderfpsslider.ShaderFpsConfig;

import net.irisshaders.iris.gui.debug.IrisDebugEntry;

import net.minecraft.client.gui.components.debug.DebugFact;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = IrisDebugEntry.class, remap = false)
public class IrisDebugEntryMixin {
	// Ordinal 2 is the "Color Space" line, the last one in the Iris group.
	@WrapOperation(
		method = "display",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gui/components/debug/DebugScreenDisplayer;addFactToGroup(Lnet/minecraft/client/gui/components/debug/DebugGroup;Ljava/lang/String;Ljava/util/function/Consumer;)V",
			ordinal = 2
		),
		require = 0
	)
	private void shader_fps_slider$addLimitLine(DebugScreenDisplayer displayer, DebugGroup group, String name,
			Consumer<DebugFact> fact, Operation<Void> original) {
		original.call(displayer, group, name, fact);
		displayer.addFactToGroup(group, "FPS Limit", line -> line.text(ShaderFpsConfig.debugText()));
	}
}
