package sk.upjs.ics;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.ResourceBundle;

public final class LanguageLoader {

    private static final String BUNDLE_BASE = "sk.upjs.ics.messages";

    private LanguageLoader() {}

    public static ResourceBundle getBundle() {
        Locale sys = normalize(detectSystemLocale());
        ResourceBundle.clearCache();
        return ResourceBundle.getBundle(BUNDLE_BASE, sys);
    }

    private static Locale detectSystemLocale() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

        try {
            if (os.contains("win")) {
                // vráti napr. "sk-SK" alebo "en-US"
                String out = exec(new String[]{"powershell", "-NoProfile", "-Command", "(Get-WinSystemLocale).Name"});
                return localeFromTag(out);
            }
            if (os.contains("mac")) {
                // AppleLocale napr. "sk_SK" alebo "en_SK"...
                String out = exec(new String[]{"defaults", "read", "-g", "AppleLocale"});
                return localeFromTag(out);
            }
        } catch (Exception ignored) {}

        // fallback
        return Locale.getDefault();
    }

    private static String exec(String[] cmd) throws Exception {
        Process p = new ProcessBuilder(cmd).redirectErrorStream(true).start();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
            String line = br.readLine();
            p.waitFor();
            return line == null ? "" : line.trim();
        }
    }

    private static Locale localeFromTag(String tag) {
        if (tag == null) return Locale.getDefault();
        tag = tag.trim().replace('_', '-');
        if (tag.isEmpty()) return Locale.getDefault();
        return Locale.forLanguageTag(tag);
    }

    private static Locale normalize(Locale locale) {
        String lang = (locale == null) ? "en" : locale.getLanguage().toLowerCase(Locale.ROOT);
        return "sk".equals(lang) ? new Locale("sk") : Locale.ENGLISH;
    }
}