package sk.upjs.ics;

import javafx.scene.Scene;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Locale;
import java.util.Objects;

public class StyleLoader {

    // cesty k CSS súborom
    private static final String LIGHT_CSS = "/sk/upjs/ics/light.css";
    private static final String DARK_CSS  = "/sk/upjs/ics/dark.css";

    public static void apply(Scene scene) {
        // vymaže všetky aktuálne pripojené stylesheety
        scene.getStylesheets().clear();

        // zistí systémovú tému a vyberie cestu k CSS
        // podmienka ? hodnota_ak_true : hodnota_ak_false;
        String cssPath = (detectSystemTheme() == Theme.DARK) ? DARK_CSS : LIGHT_CSS;

        // načíta CSS súbor z classpath podľa zvolenej cesty
        // ak je výsledok null, vráti vlastnú výnimku
        URL url = Objects.requireNonNull(
                StyleLoader.class.getResource(cssPath),
                "CSS sa nenašlo na classpath: " + cssPath
        );

        // toExternalForm mení URL na String, ktorý JavaFX vie čítať
        scene.getStylesheets().add(url.toExternalForm());
    }

    private enum Theme { LIGHT, DARK }

    // metóda, ktorá zabezpečuje detekciu systémovej témy na základe názvu OS
    private static Theme detectSystemTheme() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

        if (os.contains("win")) {
            return detectWindowsTheme();
        }
        if (os.contains("mac")) {
            return detectMacTheme();
        }

        // pre Linux (veľa distribúcií)
        return Theme.LIGHT;
    }

     // https://blog.syselement.com/home/operating-systems/windows/winstuff
    private static Theme detectWindowsTheme() {
        // príkaz na čítanie Windows registra
        String cmd = "reg query \"HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize\" /v SystemUseLightTheme";
        String out = execAndRead(cmd);

        if (out != null && out.contains("SystemUseLightTheme")) {
            // 1 = light, 0 = dark
            if (out.toLowerCase(Locale.ROOT).contains("0x0")) return Theme.DARK;
            if (out.toLowerCase(Locale.ROOT).contains("0x1")) return Theme.LIGHT;
        }
        return Theme.LIGHT;
    }

    // https://harmoniccode.blogspot.com/2021/02/poor-mans-dark-mode-detection.html
    private static Theme detectMacTheme() {
        // macos prikaz
        String out = execAndRead(new String[]{"defaults", "read", "-g", "AppleInterfaceStyle"});
        if (out != null && out.toLowerCase(Locale.ROOT).contains("dark")) {
            return Theme.DARK;
        }
        return Theme.LIGHT;
    }

    // skratka pre execAndRead pre jednoduchší zápis v kóde
    private static String execAndRead(String command) {
        return execAndRead(new String[]{command});
    }

    private static String execAndRead(String[] command) {
        try {
            // Process = bežiaci externý program
            Process p;
            // ak má pole 1 prvok, ide o jeden textový príkaz
            if (command.length == 1) {
                // spustí cez shell, aby fungovali úvodzovky v reg query
                String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
                if (os.contains("win")) {
                    // spustí sa win shell, /c zabezpečí vykonanie a skončenie príkazu, command[0] vykonáva prvý príkaz
                    p = new ProcessBuilder("cmd.exe", "/c", command[0]).redirectErrorStream(true).start();
                } else {
                    // verzia pre Mac/Linux
                    p = new ProcessBuilder("sh", "-c", command[0]).redirectErrorStream(true).start();
                }
            } else {
                // verzia bez shellu, kde každý krok je samostatný argument
                p = new ProcessBuilder(command).redirectErrorStream(true).start();
            }

            // číta stdout procesu
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                // slúži pre poskladanie textu
                StringBuilder sb = new StringBuilder();
                String line;
                // číta sa výstup riadok po riadku aj s pridaním nového riadku
                while ((line = br.readLine()) != null) sb.append(line).append('\n');
                // zabezpečí, že proces naozaj skončil
                p.waitFor();
                // premena na String s odstránením prázdnych znakov na začiatku a na konci
                String s = sb.toString().trim();
                // ak je výstup prázdny, vráti null, ak nie, vráti text
                return s.isEmpty() ? null : s;
            }
            // zachytí akúkoľvek chybu, výnimka sa ignoruje, chyba = null
        } catch (Exception ignored) {
            return null;
        }
    }
}