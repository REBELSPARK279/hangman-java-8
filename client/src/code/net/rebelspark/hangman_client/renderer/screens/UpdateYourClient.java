package code.net.rebelspark.hangman_client.renderer.screens;


import code.net.rebelspark.hangman_client.renderer.features.Label;
import code.net.rebelspark.hangman_client.renderer.features.button.Button;
import code.net.rebelspark.hangman_client.state.GameStateHandler;
import code.net.rebelspark.hangman_client.state.GameStates;
import code.net.rebelspark.hangman_client.util.CONSTANTS;
import code.net.rebelspark.hangman_client.util.LinkOpener;

import java.awt.*;

public class UpdateYourClient {

    private static final Label TOP = new Label.Properties(0.5f, 0.1f, "NEW UPDATE AVAILABLE").textSize(120).build();

    private static final Label YOUR_VERSION = new Label.Properties(0.322f /*by Creo*/, 0.25f, "Your version " + CONSTANTS.VERSION_NUMBER).textSize(45).build();
    private static final Label NEWEST_VERSION = new Label.Properties(0.667f, 0.25f, "Newest version " + CONSTANTS.NEWEST_VERISON).textSize(45).build();

    private static final Button CONTINUE = new Button.Properties(GameStates.UPDATE_GAME, "continue_anyways", 0.35f, 0.45f, () ->
            GameStateHandler.triggerDelayedSetGameState(GameStates.MAIN_MENU)).setBgColor(Color.GRAY, Color.LIGHT_GRAY).setBounds(0.25f, 0.15f)
            .setText("Continue Anyways", 52, Color.BLACK).appendBorder(5, Color.BLACK).build();
    private static final Button UPDATE = new Button.Properties(GameStates.UPDATE_GAME, "update", 0.65f, 0.45f, () ->
            LinkOpener.openLink("https://github.com/REBELSPARK279/hangman-java-8/releases")).setBgColor(Color.GRAY, Color.LIGHT_GRAY).setBounds(0.25f, 0.15f)
            .setText("Update Now", 52, Color.BLACK).appendBorder(5, Color.BLACK).build();

    private static final Label NOTICE = new Label.Properties(0.5f, 0.8f, "You must be on version " + CONSTANTS.NEWEST_VERISON +
            " to use any online features.").textColor(Color.RED).build();
    private static final Label SUBNOTICE = new Label.Properties(0.5f, 0.85f, "Or use a private server on version " + CONSTANTS.VERSION_NUMBER + ".")
            .textSize(40).textColor(Color.MAGENTA).build();

    public static void render(Graphics g) {
        TOP.render(g);

        YOUR_VERSION.render(g);
        NEWEST_VERSION.render(g);

        CONTINUE.render(g);
        UPDATE.render(g);

        NOTICE.render(g);
        SUBNOTICE.render(g);
    }
}
