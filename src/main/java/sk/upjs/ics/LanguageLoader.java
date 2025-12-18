package sk.upjs.ics;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.ResourceBundle;

public final class LanguageLoader {

    // základný názov jazykových súborov
    private static final String BUNDLE_BASE = "sk.upjs.ics.messages";

    // súkromný konštruktor, keďže je to len nástroj obsahujúci statické metódy
    private LanguageLoader() {}

    public static ResourceBundle getBundle() {
        // zistí jazyk OS a upraví ho na podporované jazyky
        Locale sys = normalize(detectSystemLocale());
        // vyčistí cache
        ResourceBundle.clearCache();
        // načíta správny jazykový balík
        return ResourceBundle.getBundle(BUNDLE_BASE, sys);
    }

    private static Locale detectSystemLocale() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

        try {
            // spustí PowerShell
            if (os.contains("win")) {
                // vráti napr. "sk-SK" alebo "en-US"
                String out = exec(new String[]{"powershell", "-NoProfile", "-Command", "(Get-WinSystemLocale).Name"});
                return localeFromTag(out);
            }
            if (os.contains("mac")) {
                // AppleLocale napr. "sk_SK" alebo "en_SK"...
                String out = exec(new String[]{"defaults", "read", "-g", "AppleLocale"});
                // vracia správny Locale na základe textu, ktorý sme dostali
                return localeFromTag(out);
            }
        } catch (Exception ignored) {}

        return Locale.getDefault();
    }

    // spustí príkaz a vráti 1. riadok výstupu
    private static String exec(String[] cmd) throws Exception {
        Process p = new ProcessBuilder(cmd).redirectErrorStream(true).start();
        // čítanie výstupu procesu aj s ohľadom na UTF-8
        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
            // prečíta iba prvý riadok výstupu
            String line = br.readLine();
            // počká, kým proces skončí
            p.waitFor();
            // ak neprišiel žiadny riadok, vráti "", inak vráti prvý riadok bez okrajových medzier
            return line == null ? "" : line.trim();
        }
    }

    // zoberie reťazec typu "sk-SK" alebo "en_US" a spraví z neho Locale
    private static Locale localeFromTag(String tag) {
        // ak je vstup null, použije sa default locale systému
        if (tag == null) return Locale.getDefault();
        // zjednotenie formátu
        tag = tag.trim().replace('_', '-');
        // ak je po úprave prázdny = fallback na default
        if (tag.isEmpty()) return Locale.getDefault();
        // vytvorí Locale podľa tagu
        return Locale.forLanguageTag(tag);
    }

    // zredukuje jazyk len na SK alebo EN
    private static Locale normalize(Locale locale) {
        // ak locale je null, nastav EN, inak zober jazyk a ulož do lowercase
        String lang = (locale == null) ? "en" : locale.getLanguage().toLowerCase(Locale.ROOT);
        // ak je jazyk SK, vráť slovenčinu, inak vždy nastav angličtinu
        return "sk".equals(lang) ? new Locale("sk") : Locale.ENGLISH;
    }
}