package com.btwvnfontfix.mixin;

import com.btwvnfontfix.StartupFontFixer;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Fallback trigger at the end of {@link MinecraftClient#initializeGame()} for launches that
 * bypass {@code TitleScreen} (for example, auto-connecting directly to a server via CLI args).
 */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
	@Inject(method = "initializeGame", at = @At("TAIL"))
	private void btwVnFontFix$onInitializeGameTail(CallbackInfo ci) {
		StartupFontFixer.applyOnce((MinecraftClient) (Object) this, "MinecraftClient#initializeGame");
	}
}
