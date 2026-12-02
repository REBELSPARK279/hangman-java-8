package code.net.rebelspark.hangman_client.keybinds.screens;

import code.net.rebelspark.hangman_client.init.file_readers.WordStatsReader;
import code.net.rebelspark.hangman_client.keybinds.handlers.KeybindInterface;
import code.net.rebelspark.hangman_client.renderer.features.Keyboard;
import code.net.rebelspark.hangman_client.renderer.screens.SuggestWord;
import code.net.rebelspark.hangman_client.renderer.screens.WordStatsMenu;
import code.net.rebelspark.hangman_client.state.GameStateHandler;
import code.net.rebelspark.hangman_client.state.GameStates;
import code.net.rebelspark.hangman_client.util.Logger;

import java.awt.event.KeyEvent;

public class WordStats_Keybinds implements KeybindInterface {
    @Override
    public void acceptKey(int KEY) {
        if (KEY == KeyEvent.VK_ESCAPE) {
            GameStateHandler.setGameState(GameStates.GAME_MENU);
        } else if (KEY == KeyEvent.VK_BACK_SPACE) {
            WordStatsMenu.backspace();
        } else {
            WordStatsMenu.receiveInput(Keyboard.VkIntToKeys(KEY));
        }
    }
}
