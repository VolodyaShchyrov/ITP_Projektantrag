package view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

/**
 * Main menu view (M-01) displaying the three primary mode cards:
 * Quiz, Spiel, and Verwaltung, plus the currently active category.
 */
public class MenuView extends JPanel {
    private final UiTheme.RoundedButton quizButton;
    private final UiTheme.RoundedButton gameButton;
    private final UiTheme.RoundedButton managementButton;
    private final JLabel activeCategoryLabel;

    public MenuView() {
        setLayout(new BorderLayout(0, 16));
        setBackground(UiTheme.SURFACE_BG);
        setBorder(BorderFactory.createEmptyBorder(26, 28, 18, 28));

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 24, 0));
        cardsPanel.setOpaque(false);

        quizButton = createModeCard("Quiz", UiTheme.QUIZ_BLUE);
        gameButton = createModeCard("Spiel", UiTheme.SPIEL_GREEN);
        managementButton = createModeCard("Verwaltung", UiTheme.VERWALTUNG_RED);

        cardsPanel.add(quizButton);
        cardsPanel.add(gameButton);
        cardsPanel.add(managementButton);

        activeCategoryLabel = new JLabel("Aktive Kategorie: Softwareentwicklung (OOP)", SwingConstants.CENTER);
        activeCategoryLabel.setFont(UiTheme.BODY_FONT);
        activeCategoryLabel.setForeground(UiTheme.TEXT_MUTED);

        add(cardsPanel, BorderLayout.CENTER);
        add(activeCategoryLabel, BorderLayout.SOUTH);
    }

    private UiTheme.RoundedButton createModeCard(String title, Color bg) {
        UiTheme.RoundedButton button = new UiTheme.RoundedButton(title, bg, Color.BLACK);
        button.setFont(UiTheme.TILE_FONT);
        button.setArc(26);
        return button;
    }

    public void setActiveCategoryText(String category) {
        activeCategoryLabel.setText("Aktive Kategorie: " + category);
    }

    public JButton getQuizButton() {
        return quizButton;
    }

    public JButton getGameButton() {
        return gameButton;
    }

    public JButton getManagementButton() {
        return managementButton;
    }
}
