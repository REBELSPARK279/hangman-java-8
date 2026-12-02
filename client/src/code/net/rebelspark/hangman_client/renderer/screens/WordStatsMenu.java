package code.net.rebelspark.hangman_client.renderer.screens;

import code.net.rebelspark.hangman_client.init.file_readers.WordStatsReader;
import code.net.rebelspark.hangman_client.init.regestries.Fonts;
import code.net.rebelspark.hangman_client.renderer.GamePanel;
import code.net.rebelspark.hangman_client.renderer.features.Keyboard;
import code.net.rebelspark.hangman_client.renderer.features.Paragraph;
import code.net.rebelspark.hangman_client.state.GameStateHandler;
import code.net.rebelspark.hangman_client.state.GameStates;
import code.net.rebelspark.hangman_client.renderer.features.Label;
import code.net.rebelspark.hangman_client.renderer.features.button.Button;
import code.net.rebelspark.hangman_client.util.Logger;

import java.awt.*;

public class WordStatsMenu {

    private static String typed = "";

    private static String defaultTyped;

    private static String text;

    static {
        loadList();
        defaultTyped = text;
    }

    private static final Button BACK = new Button.Properties(GameStates.WORD_STATS_VIEWER, "back_button", 0.02f, 0.02f, () -> {
        GameStateHandler.triggerDelayedSetGameState(GameStates.GAME_MENU);
    }).setText("<--", 55, Color.BLACK, Color.BLUE).build();

    private static final Paragraph STATS_VIEWER = new Paragraph.Properties(GameStates.WORD_STATS_VIEWER, "stats_viewer",
            0.5f, 0.025f, 0.48f, 0.95f).textConfig(text, 45, Color.BLACK, Fonts.RUBIK).drawFromTopLeft().build();

    private static final Keyboard BOARD = new Keyboard(GameStates.WORD_STATS_VIEWER, 0f, 0.5f, WordStatsMenu::receiveInput);

    private static final Label LABEL = new Label.Properties(0.25f, 0.15f, "").textSize(75).build();

    public static void receiveInput(final Keyboard.KEYS keys) {
        if (keys.equals(Keyboard.KEYS.UNKNOWN)) {
            return;
        }
        final String key = keys.toString().toLowerCase().substring(0, 1);
        if (typed.length() < 12) {
            typed += key;
            LABEL.setText(typed);
            loadList();
        }
    }

    private static void loadList() {
        StringBuilder builder = new StringBuilder();
        for (String word: WordStatsReader.WORD_STATS.keySet()) {
            if (word.contains(typed)) {
                int[] vals = WordStatsReader.WORD_STATS.get(word);
                builder.append("--> ").append(word.substring(0, 1).toUpperCase()).append(word.substring(1)).append("  -----  Wins: ")
                        .append(vals[0]).append(", Losses: ").append(vals[1]).append(", Avg wrong guesses: ").append(vals[2] / (double) (vals[0] +
                                vals[1])).append(".").append("\n");
            }
        }
        Logger.DEBUG(builder.toString());
        text = builder.toString();
        if (STATS_VIEWER != null) {
            STATS_VIEWER.setText(text);
        }
    }

    public static void backspace() {
        if (!typed.isEmpty()) {
            typed = typed.substring(0, typed.length() - 1);
            LABEL.setText(typed);
            if (typed.isEmpty()) {
                text = defaultTyped;
            } else {
                loadList();
            }
        }
    }

    public static void render(Graphics g) {
        BACK.render(g);
        STATS_VIEWER.render(g);
        BOARD.render(g);
        LABEL.render(g);
    }
}
