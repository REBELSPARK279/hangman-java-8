package code.net.rebelspark.hangman_client.eventHandlers;

import code.net.rebelspark.hangman_client.renderer.GamePanel;
import code.net.rebelspark.hangman_client.renderer.features.Paragraph;
import code.net.rebelspark.hangman_client.renderer.features.interfaces.ScrollableFeature;
import code.net.rebelspark.hangman_client.state.GameStateHandler;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

public class MouseWheelHandler implements MouseWheelListener {
    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        for (ScrollableFeature feature: Paragraph.paragraphs) {
            if (GameStateHandler.getGameState() == feature.getRenderScreen()) {
                feature.mouseScrolled(e);
            }
        }
        GamePanel.panel.repaint();
    }
}
