package code.net.rebelspark.hangman_client.init.verifications;

import code.net.rebelspark.hangman_client.networking.GithubVersionChecker;
import code.net.rebelspark.hangman_client.state.GameStateHandler;
import code.net.rebelspark.hangman_client.state.GameStates;
import code.net.rebelspark.hangman_client.util.CONSTANTS;
import code.net.rebelspark.hangman_client.util.Logger;

import java.io.IOException;

public class VersionVerification {
    public static void validifyVersion(final boolean showPopup) {
        new Thread(() -> {
            try {
                String latest = GithubVersionChecker.getLatestVersion();

                Logger.INFO("Installed: " + CONSTANTS.VERSION_NUMBER);
                Logger.INFO("GitHub: " + latest);

                if (!latest.equalsIgnoreCase(CONSTANTS.VERSION_NUMBER)) {
                    Logger.WARN("Version differs from GitHub!");
                    if (showPopup) {
                        GameStateHandler.setGameState(GameStates.UPDATE_GAME);
                    }
                }

            } catch (IOException e) {
                System.out.println("Unable to check for updates.");
            }
        }, "GitHub-Version-Check").start();
    }
}
