package code.net.rebelspark.hangman_client.renderer.features;

import code.net.rebelspark.hangman_client.eventHandlers.MouseMovementHandler;
import code.net.rebelspark.hangman_client.init.regestries.Fonts;
import code.net.rebelspark.hangman_client.renderer.GamePanel;
import code.net.rebelspark.hangman_client.renderer.features.interfaces.ScrollableFeature;
import code.net.rebelspark.hangman_client.state.GameStates;
import code.net.rebelspark.hangman_client.util.Logger;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.util.ArrayList;
import java.util.HashSet;

public class Paragraph implements ScrollableFeature {

    protected static class Hitbox {
        private int hitboxX;
        private int hitboxY;
        private int hitboxW;
        private int hitboxH;

        private Hitbox(){}

        private void setHitbox(int x, int y, int w, int h) {
            hitboxX = x;
            hitboxY = y;
            hitboxW = w;
            hitboxH = h;
        }

        private void disableHitbox() {
            hitboxX = -1;
            hitboxY = -1;
            hitboxW = 0;
            hitboxH = 0;
        }

        private boolean checkBounds() {
            int mouseX = MouseMovementHandler.getMouseX();
            int mouseY = MouseMovementHandler.getMouseY();
            return((mouseX >= hitboxX) && (mouseX <= hitboxX + hitboxW) && (mouseY >= hitboxY) && (mouseY <= hitboxY + hitboxH));
        }

        public String toString() {
            return ("hitbox [x " + hitboxX + ", y " + hitboxY + ", w " + hitboxW + ", h " + hitboxH + "]");
        }

    }

    public static HashSet<Paragraph> paragraphs = new HashSet<>();

    private GameStates state;
    private String name;
    private float x;
    private float y;
    private float w;
    private float h;

    private Font font;
    private float textSize;
    private Color textColor;
    private String text;

    boolean fromTopLeft;

    Hitbox hitbox = new Hitbox();

    float scroll = 0f;
    float scrollMax;

    private Paragraph(GameStates state, String name, float x, float y, float w, float h, Font font, float textSize, Color textColor, String text, boolean fromTopLeft) {
        this.state = state;
        this.name = name;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.font = font;
        this.textSize = textSize;
        this.textColor = textColor;
        this.text = text;
        this.fromTopLeft = fromTopLeft;

        paragraphs.add(this);
    }

    @Override
    public void mouseScrolled(MouseWheelEvent e) {
        if (hitbox.checkBounds()) {
            double roughRot = e.getPreciseWheelRotation();
            scroll -= (int)(roughRot > 0d? Math.ceil(roughRot): Math.floor(roughRot));
            scroll = Math.max(Math.min(0f, -scrollMax + 6), Math.min(0f, scroll));
        }
    }

    @Override
    public GameStates getRenderScreen() {
        return (state);
    }

    public void setText(String text) {
        this.text = text;
    }

    public static class Properties {
        private enum PROPS {
            FONT,
            BG_COLOR,
            TEXT_COLOR,
            TEXT_SIZE
        }
        public final HashSet<PROPS> APPLIED_PROPERTIES = new HashSet<>();

        private GameStates screen;
        private String name;
        private float x;
        private float y;
        private float w;
        private float h;

        private Font font;
        private float textSize;
        private Color textColor;
        private String text;

        boolean fromTopLeft = false;

        public Properties(GameStates screen, String name, float x, float y, float w, float h) {
            this.screen = screen;
            this.name = name;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }

        public Properties textConfig(String text, int textSize, Color textColor, Font font) {
            this.text = text;
            this.textSize = (float)(textSize / 1080.0);
            this.textColor = textColor;
            this.font = font;
            return (this);
        }

        public Properties drawFromTopLeft() {
            this.fromTopLeft = true;
            return (this);
        }

        public Paragraph build() {
            return new Paragraph(screen, name, x, y, w, h, font, textSize, textColor, text, fromTopLeft);
        }

    }

    public void render(Graphics g) {
        final int WINDOW_HEIGHT = GamePanel.panel.getHeight();
        final int WINDOW_WIDTH = GamePanel.panel.getWidth();
        Graphics2D g2d = (Graphics2D)g.create();
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.setFont(Fonts.RUBIK.deriveFont(textSize * WINDOW_HEIGHT));
        FontMetrics fontMetrics = g2d.getFontMetrics();
        ArrayList<String> lines = new ArrayList<>();
        final int roomForText = (int)(w * WINDOW_WIDTH);
        for (String largeSegment: this.text.split("\n", -1)) {
            String builder = "";
            for (String segment : largeSegment.split(" ")) {
                if (fontMetrics.stringWidth(segment) > roomForText) {
                    if (!builder.isEmpty()) {
                        lines.add(builder);
                        builder = "";
                    }
                    for (char letter: segment.toCharArray()) {
                        String potentialLine = builder + letter;
                        if (fontMetrics.stringWidth(potentialLine) > roomForText && !builder.isEmpty()) {
                            lines.add(builder);
                            builder = String.valueOf(letter);
                        } else {
                            builder = potentialLine;
                        }
                    }
                } else {
                    String potentialLine = builder + (builder.isEmpty()? "": " ") + segment;
                    if (fontMetrics.stringWidth(potentialLine) > roomForText && !builder.isEmpty()) {
                        lines.add(builder);
                        builder = segment;
                    } else {
                        builder = potentialLine;
                    }
                }
            }
            lines.add(builder);
        }

        final int W = (int)(w * WINDOW_WIDTH);
        final int H = (int)(h * WINDOW_HEIGHT);
        final int X = (int)(x * WINDOW_WIDTH) - (fromTopLeft? 0: W / 2);
        final int Y = (int)(y * WINDOW_HEIGHT) - (fromTopLeft? 0: H / 2);

        hitbox.setHitbox(X, Y, W, H);

        g.setColor(Color.GRAY);
        g.fillRect(X, Y, W, H);
        g2d.clipRect(X, Y, W, H);
        g2d.setColor(textColor);
        final int STRING_HEIGHT = fontMetrics.getAscent() + fontMetrics.getDescent();
        for (int i = 0; i < lines.size(); i++) {
            final float LINE_Y = ((i + 1 + scroll) * STRING_HEIGHT);
            if (LINE_Y + fontMetrics.getDescent() < Y) {
                continue;
            }
            if (LINE_Y - fontMetrics.getAscent() > Y + H) {
                break;
            }
            g2d.drawString(lines.get(i), X, Y + LINE_Y);
        }

        scrollMax = (float)(lines.size());
        scroll = Math.max(Math.min(0f, -scrollMax + 6), Math.min(0f, scroll));

        g2d.dispose();
    }
}