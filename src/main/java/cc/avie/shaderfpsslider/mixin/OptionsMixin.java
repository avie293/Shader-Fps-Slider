package cc.avie.shaderfpsslider.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import cc.avie.shaderfpsslider.ToggleKey;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;

import org.apache.commons.lang3.ArrayUtils;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Options.class)
public class OptionsMixin {
	@WrapOperation(
		method = "<init>",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/client/Options;keyMappings:[Lnet/minecraft/client/KeyMapping;",
			opcode = Opcodes.PUTFIELD
		)
	)
	private void shader_fps_slider$addToggleKey(Options options, KeyMapping[] keyMappings, Operation<Void> original) {
		original.call(options, ArrayUtils.add(keyMappings, ToggleKey.KEY));
	}
}
