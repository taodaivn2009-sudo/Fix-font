package com.btwvnfontfix;

import com.btwvnfontfix.mixin.TextRendererAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.resource.language.LanguageDefinition;
import net.minecraft.client.resource.language.LanguageManager;
import net.minecraft.resource.ResourceManager;

import java.util.SortedSet;

/**
 * Applies the startup Vietnamese / Unicode font synchronization fix once per client launch.
 *
 * <p>In Minecraft 1.6.4 (including BTW CE 3.1.1), {@code MinecraftClient#initializeGame} checks
 * {@code MinecraftClient.class.getResource("/lang/" + options.language + ".lang") != null}
 * before calling {@code TextRenderer#setUnicode} and {@code TextRenderer#setRightToLeft}.
 * Because 1.6.4 resource-pack / addon translations live under {@code assets/.../lang/vi_VN.lang}
 * rather than the legacy pre-1.6 {@code /lang/} classpath path, that check returns {@code null}
 * and leaves {@code TextRenderer} stuck with {@code unicode = false} until the player manually
 * re-clicks Vietnamese in {@code LanguageOptionsScreen}.</p>
 */
public final class StartupFontFixer {
	private static final String LOG_PREFIX = "[BTW-VN-FontFix]";
	private static final String VIETNAMESE_CODE = "vi_vn";
	private static boolean fixedOnStartup = false;

	private StartupFontFixer() {
	}

	public static boolean isVietnameseLanguageCode(String code) {
		return code != null && VIETNAMESE_CODE.equalsIgnoreCase(code.trim());
	}

	public static void applyOnce(MinecraftClient client, String triggerSource) {
		if (fixedOnStartup) {
			return;
		}
		if (client == null) {
			return;
		}

		GameOptions options = client.options;
		LanguageManager languageManager = client.getLanguageManager();
		TextRenderer textRenderer = client.textRenderer;
		if (options == null || languageManager == null || textRenderer == null) {
			return;
		}

		fixedOnStartup = true;

		try {
			ResourceManager resourceManager = client.getResourceManager();

			// Ensure language metadata from active resource packs / translation addons is populated.
			SortedSet<?> availableLanguages = languageManager.getAllLanguages();
			if (availableLanguages == null || availableLanguages.isEmpty()) {
				client.reloadResources();
				availableLanguages = languageManager.getAllLanguages();
			}

			String configuredCode = options.language;
			LanguageDefinition currentDef = languageManager.getLanguage();
			LanguageDefinition matchedDef = findMatchingLanguage(availableLanguages, configuredCode);

			boolean languageRebound = false;
			if (matchedDef != null) {
				if (currentDef == null || !matchedDef.getCode().equals(currentDef.getCode())) {
					languageManager.setLanguage(matchedDef);
					languageRebound = true;
				}
				if (configuredCode == null || !matchedDef.getCode().equals(configuredCode)) {
					options.language = matchedDef.getCode();
				}
			}

			String effectiveCode = configuredCode;
			if ((effectiveCode == null || effectiveCode.trim().isEmpty()) && languageManager.getLanguage() != null) {
				effectiveCode = languageManager.getLanguage().getCode();
			}

			boolean isVietnamese = isVietnameseLanguageCode(effectiveCode);

			// Only trigger a full resource reload if we had to rebind the active language
			// (e.g. case mismatch vi_vn -> vi_VN). Calling reloadResources() instead of
			// languageManager.reload() preserves BTW addon language extensions loaded by
			// other ResourceReloadListeners, matching GuiSlotLanguage's exact behavior.
			if (languageRebound) {
				client.reloadResources();
			}

			boolean shouldUseUnicode = isVietnamese || languageManager.forcesUnicodeFont();
			boolean isRightToLeft = languageManager.isRightToLeft();

			if (shouldUseUnicode || isRightToLeft || languageRebound) {
				textRenderer.setUnicode(shouldUseUnicode);
				textRenderer.setRightToLeft(isRightToLeft);

				if (resourceManager != null) {
					textRenderer.reload(resourceManager);
				}

				((TextRendererAccessor) textRenderer).btwVnFontFix$invokeReadGlyphSizes();

				System.out.println(
					LOG_PREFIX + " Applied startup font fix via " + triggerSource
						+ " (lang=" + effectiveCode
						+ ", unicode=" + shouldUseUnicode
						+ ", bidi=" + isRightToLeft
						+ ", rebound=" + languageRebound + ")."
				);
			}
		} catch (Throwable throwable) {
			System.err.println(LOG_PREFIX + " Failed to apply startup font fix safely; continuing startup.");
			throwable.printStackTrace();
		}
	}

	private static LanguageDefinition findMatchingLanguage(SortedSet<?> languages, String targetCode) {
		if (languages == null || targetCode == null || targetCode.trim().isEmpty()) {
			return null;
		}

		String trimmed = targetCode.trim();
		LanguageDefinition caseInsensitiveMatch = null;
		for (Object entry : languages) {
			if (!(entry instanceof LanguageDefinition)) {
				continue;
			}
			LanguageDefinition def = (LanguageDefinition) entry;
			String code = def.getCode();
			if (code == null) {
				continue;
			}
			if (code.equals(trimmed)) {
				return def;
			}
			if (caseInsensitiveMatch == null && code.equalsIgnoreCase(trimmed)) {
				caseInsensitiveMatch = def;
			}
		}
		return caseInsensitiveMatch;
	}
}
