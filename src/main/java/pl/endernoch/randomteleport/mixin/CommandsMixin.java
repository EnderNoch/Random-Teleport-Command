package pl.endernoch.randomteleport.mixin;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.endernoch.randomteleport.RandomTeleport;

/** Adds /rtp next to the vanilla commands, so Fabric API is not needed. */
@Mixin(Commands.class)
public abstract class CommandsMixin {
	// Since 26.4 the vanilla commands go into the dispatcher here, not in the Commands constructor.
	@Inject(method = "registerVanillaCommands", at = @At("TAIL"))
	private static void randomTeleport$register(CommandDispatcher<CommandSourceStack> dispatcher, Commands.CommandSelection selection, CommandBuildContext context, CallbackInfo ci) {
		RandomTeleport.register(dispatcher);
	}
}
