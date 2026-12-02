package code.net.rebelspark.hangman_client.renderer.features.interfaces;

import code.net.rebelspark.hangman_client.state.GameStates;

import java.awt.event.MouseWheelEvent;

public interface ScrollableFeature {
    void mouseScrolled(MouseWheelEvent e);
    GameStates getRenderScreen();
}
