package com.btwvnfontfix.mixin;

import com.btwvnfontfix.StartupFontFixer;
import net.minecraft.client.resource.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Ensures {@link LanguageManager#forcesUnicodeFont()} always returns {@code true}
 * when Vietnamese ({@code vi_VN}) is selected, even if fallback English keys or
 * addon language extensions drop the non-ASCII ratio below Minecraft 1.6.4's 10% threshold.
 */
@Mixin(LanguageManager.class)
public abstract class LanguageManagerMixin {
	@Shadow
	private String currentLanguageCode;

	@Inject(method = "forcesUnicodeFont", at = @At("RETURN"), cancellable = true)
	private void btwVnFontFix$forceUnicodeForVietnamese(CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() && StartupFontFixer.isVietnameseLanguageCode(this.currentLanguageCode)) {
			cir.setReturnValue(true);
		}
	}
}
