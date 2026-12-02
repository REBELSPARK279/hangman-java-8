package code.net.rebelspark.hangman_client.util;

import java.awt.*;
import java.io.IOException;
import java.net.URI;

public class LinkOpener {
    public static void openLink(String url) {
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            try {
                Desktop.getDesktop().browse(URI.create(url));
            } catch (IOException | IllegalArgumentException e) {
                Logger.CRITICAL(e);
                Logger.CRITICAL("Failed to open link: " + url);
            }
        } else {
            Logger.WARN("Opening links is not supported.");
        }
    }
}
