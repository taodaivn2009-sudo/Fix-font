package com.btwvnfontfix.mixin;

import com.btwvnfontfix.StartupFontFixer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Triggers the one-time startup font fix right before the first TitleScreen layout runs,
 * so main menu labels and cached text widths immediately use the Unicode font.
 */
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
	@Inject(method = "init", at = @At("HEAD"))
	private void btwVnFontFix$onFirstTitleScreenInit(CallbackInfo ci) {
		StartupFontFixer.applyOnce(MinecraftClient.getInstance(), "TitleScreen#init");
	}
}
