package sk.upjs.ics;

import javafx.scene.Scene;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Locale;
import java.util.Objects;

public class StyleLoader {

    private static final String LIGHT_CSS = "/sk/upjs/ics/light.css"; // alebo /sk/upjs/ics/light.css
    private static final String DARK_CSS  = "/sk/upjs/ics/dark.css";  // alebo /sk/upjs/ics/dark.css

    public static void apply(Scene scene) {
        scene.getStylesheets().clear();

        String cssPath = (detectSystemTheme() == Theme.DARK) ? DARK_CSS : LIGHT_CSS;

        URL url = Objects.requireNonNull(
                StyleLoader.class.getResource(cssPath),
                "CSS sa nenašlo na classpath: " + cssPath
        );

        scene.getStylesheets().add(url.toExternalForm());
    }

    private enum Theme { LIGHT, DARK }

    private static Theme detectSystemTheme() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

        if (os.contains("win")) {
            return detectWindowsTheme();
        }
        if (os.contains("mac")) {
            return detectMacTheme();
        }

        // Linux / ostatné: fallback
        return Theme.LIGHT;
    }

    /**
     * Windows 10/11: HKCU\...\Personalize\AppsUseLightTheme
     * 1 = light, 0 = dark
     */
    private static Theme detectWindowsTheme() {
        String cmd = "reg query \"HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize\" /v SystemUseLightTheme";
        String out = execAndRead(cmd);

        if (out != null && out.contains("AppsUseLightTheme")) {
            // typicky: AppsUseLightTheme    REG_DWORD    0x0
            if (out.toLowerCase(Locale.ROOT).contains("0x0")) return Theme.DARK;
            if (out.toLowerCase(Locale.ROOT).contains("0x1")) return Theme.LIGHT;
        }
        return Theme.LIGHT;
    }

    /**
     * macOS: defaults read -g AppleInterfaceStyle
     * "Dark" => dark, inak light (príkaz môže skončiť chybou v light mode)
     */
    private static Theme detectMacTheme() {
        String out = execAndRead(new String[]{"defaults", "read", "-g", "AppleInterfaceStyle"});
        if (out != null && out.toLowerCase(Locale.ROOT).contains("dark")) {
            return Theme.DARK;
        }
        return Theme.LIGHT;
    }

    private static String execAndRead(String command) {
        return execAndRead(new String[]{command});
    }

    private static String execAndRead(String[] command) {
        try {
            Process p;
            if (command.length == 1) {
                // spusti cez shell, aby fungovali uvozovky v reg query
                String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
                if (os.contains("win")) {
                    p = new ProcessBuilder("cmd.exe", "/c", command[0]).redirectErrorStream(true).start();
                } else {
                    p = new ProcessBuilder("sh", "-c", command[0]).redirectErrorStream(true).start();
                }
            } else {
                p = new ProcessBuilder(command).redirectErrorStream(true).start();
            }

            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) sb.append(line).append('\n');
                p.waitFor();
                String s = sb.toString().trim();
                return s.isEmpty() ? null : s;
            }
        } catch (Exception ignored) {
            return null;
        }
    }
}