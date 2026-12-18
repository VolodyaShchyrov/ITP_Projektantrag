package view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.UIManager;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.io.File;
import java.io.IOException;

/**
 * Shared color palette, fonts, and rounded Swing components for Wordery views.
 */
public final class UiTheme {
    public static final Color HEADER_BLUE = new Color(0x70, 0x9E, 0xC4);
    public static final Color QUIZ_BLUE = new Color(0x38, 0xB6, 0xFF);
    public static final Color SPIEL_GREEN = new Color(0x18, 0xE8, 0x4E);
    public static final Color VERWALTUNG_RED = new Color(0xF0, 0x52, 0x52);

    public static final Color SUCCESS_GREEN = new Color(0x16, 0xA3, 0x4A);
    public static final Color ERROR_RED = new Color(0xDC, 0x26, 0x26);
    public static final Color DUOLINGO_GREEN = new Color(0x58, 0xCC, 0x02);
    public static final Color ACTION_BLUE = new Color(0x25, 0x63, 0xEB);

    public static final Color SURFACE_BG = Color.WHITE;
    public static final Color INFO_BAR_BG = new Color(0xDF, 0xE7, 0xEF);
    public static final Color CARD_BORDER = new Color(0x94, 0xA3, 0xB8);
    public static final Color TEXT_DARK = new Color(0x1E, 0x29, 0x3B);
    public static final Color TEXT_MUTED = new Color(0x47, 0x55, 0x69);

    private static final String FEATHER_FONT_PATH = "/Users/tymoshenkonazar/Library/Fonts/Duolingo Feather Bold.ttf";
    private static final Font BASE_UI_FONT = loadBaseUiFont();

    public static final Font LOGO_FONT = font(30f);
    public static final Font TILE_FONT = font(24f);
    public static final Font TITLE_FONT = font(20f);
    public static final Font QUESTION_FONT = font(18f);
    public static final Font BODY_FONT = font(14f);
    public static final Font BOLD_BODY_FONT = font(14f);
    public static final Font SMALL_FONT = font(12f);

    private UiTheme() {
    }

    private static Font loadBaseUiFont() {
        File fontFile = new File(FEATHER_FONT_PATH);
        if (fontFile.exists()) {
            try {
                Font loaded = Font.createFont(Font.TRUETYPE_FONT, fontFile);
                GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(loaded);
                return loaded;
            } catch (FontFormatException | IOException ignored) {
                // Fall back to SansSerif if custom font cannot be loaded.
            }
        }
        return new Font("SansSerif", Font.BOLD, 14);
    }

    public static Font font(float size) {
        return BASE_UI_FONT.deriveFont(size);
    }

    public static void applyGlobalFontDefaults() {
        String[] keys = {
                "Label.font", "Button.font", "ComboBox.font",
                "Table.font", "TableHeader.font", "TextField.font",
                "OptionPane.messageFont", "OptionPane.buttonFont"
        };
        for (String key : keys) {
            UIManager.put(key, BODY_FONT);
        }
    }

    /**
     * Rounded button supporting custom background and optional border.
     */
    public static class RoundedButton extends JButton {
        private int arc = 22;
        private Color borderColor;

        public RoundedButton(String text, Color background, Color foreground) {
            super(text);
            setBackground(background);
            setForeground(foreground);
            setFont(BOLD_BODY_FONT);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        }

        public void setArc(int arc) {
            this.arc = arc;
            repaint();
        }

        public void setBorderColor(Color borderColor) {
            this.borderColor = borderColor;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = getBackground();
            if (getModel().isPressed()) {
                fill = fill.darker();
            } else if (getModel().isRollover() && isEnabled()) {
                fill = brighten(fill, 0.08f);
            }
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);

            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            }
            g2.dispose();
            super.paintComponent(g);
        }

        private Color brighten(Color c, float factor) {
            int r = Math.min(255, (int) (c.getRed() + (255 - c.getRed()) * factor));
            int g = Math.min(255, (int) (c.getGreen() + (255 - c.getGreen()) * factor));
            int b = Math.min(255, (int) (c.getBlue() + (255 - c.getBlue()) * factor));
            return new Color(r, g, b);
        }
    }

    /**
     * Rounded container panel with customizable background and border color.
     */
    public static class RoundedPanel extends JPanel {
        private final int arc;
        private Color borderColor;

        public RoundedPanel(int arc, Color background, Color borderColor) {
            this.arc = arc;
            this.borderColor = borderColor;
            setBackground(background);
            setOpaque(false);
        }

        public void setBorderColor(Color borderColor) {
            this.borderColor = borderColor;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
