package view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base UI for the "Spiel" mode (word scramble / letter puzzle),
 * providing clickable letter tiles and working control buttons.
 */
public class GameView extends JPanel {
    private final JLabel statusLabel;
    private final JLabel hintLabel;
    private final JLabel assembledWordLabel;
    private final JLabel feedbackLabel;
    private final JPanel lettersPanel;

    private final UiTheme.RoundedButton checkButton;
    private final UiTheme.RoundedButton resetButton;
    private final UiTheme.RoundedButton nextWordButton;
    private final UiTheme.RoundedButton backButton;

    private final List<UiTheme.RoundedButton> letterButtons = new ArrayList<>();
    private String targetWord = "";

    public GameView() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UiTheme.SURFACE_BG);
        setBorder(BorderFactory.createEmptyBorder(18, 32, 18, 32));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        JLabel title = new JLabel("Wortspiel – Buchstabensalat");
        title.setFont(UiTheme.TITLE_FONT);
        title.setForeground(UiTheme.TEXT_DARK);

        statusLabel = new JLabel("Punkte: 0", SwingConstants.RIGHT);
        statusLabel.setFont(UiTheme.BOLD_BODY_FONT);
        statusLabel.setForeground(UiTheme.TEXT_MUTED);

        headerPanel.add(title, BorderLayout.WEST);
        headerPanel.add(statusLabel, BorderLayout.EAST);

        UiTheme.RoundedPanel centerCard = new UiTheme.RoundedPanel(18, new Color(0xF8, 0xFA, 0xFC), UiTheme.CARD_BORDER);
        centerCard.setLayout(new BorderLayout(0, 14));
        centerCard.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        hintLabel = new JLabel("<html>Hinweis: ...</html>", SwingConstants.CENTER);
        hintLabel.setFont(UiTheme.BODY_FONT);
        hintLabel.setForeground(UiTheme.TEXT_DARK);

        assembledWordLabel = new JLabel("_ _ _", SwingConstants.CENTER);
        assembledWordLabel.setFont(new Font("Monospaced", Font.BOLD, 24));
        assembledWordLabel.setForeground(UiTheme.ACTION_BLUE);

        lettersPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        lettersPanel.setOpaque(false);

        feedbackLabel = new JLabel("Klicke die Buchstaben in der richtigen Reihenfolge an.", SwingConstants.CENTER);
        feedbackLabel.setFont(UiTheme.BODY_FONT);
        feedbackLabel.setForeground(UiTheme.TEXT_MUTED);

        centerCard.add(hintLabel, BorderLayout.NORTH);
        centerCard.add(assembledWordLabel, BorderLayout.CENTER);

        JPanel lowerCenter = new JPanel(new BorderLayout(0, 8));
        lowerCenter.setOpaque(false);
        lowerCenter.add(lettersPanel, BorderLayout.CENTER);
        lowerCenter.add(feedbackLabel, BorderLayout.SOUTH);
        centerCard.add(lowerCenter, BorderLayout.SOUTH);

        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        controlsPanel.setOpaque(false);

        checkButton = new UiTheme.RoundedButton("Prüfen", UiTheme.SUCCESS_GREEN, Color.WHITE);
        resetButton = new UiTheme.RoundedButton("Zurücksetzen", new Color(0xE2, 0xE8, 0xF0), UiTheme.TEXT_DARK);
        nextWordButton = new UiTheme.RoundedButton("Nächstes Wort", UiTheme.ACTION_BLUE, Color.WHITE);
        backButton = new UiTheme.RoundedButton("Hauptmenü", new Color(0xF1, 0xF5, 0xF9), UiTheme.TEXT_MUTED);
        backButton.setBorderColor(UiTheme.CARD_BORDER);

        controlsPanel.add(checkButton);
        controlsPanel.add(resetButton);
        controlsPanel.add(nextWordButton);
        controlsPanel.add(backButton);

        add(headerPanel, BorderLayout.NORTH);
        add(centerCard, BorderLayout.CENTER);
        add(controlsPanel, BorderLayout.SOUTH);
    }

    public void loadPuzzle(String word, String definition, int score) {
        this.targetWord = word.replaceAll("\\s*\\(.*?\\)", "").trim().toUpperCase();
        statusLabel.setText("Punkte: " + score);
        hintLabel.setText("<html><b>Gesucht:</b> " + definition + "</html>");
        assembledWordLabel.setText("");
        feedbackLabel.setForeground(UiTheme.TEXT_MUTED);
        feedbackLabel.setText("Klicke die Buchstaben in der richtigen Reihenfolge an.");

        lettersPanel.removeAll();
        letterButtons.clear();

        List<Character> chars = new ArrayList<>();
        for (char c : targetWord.toCharArray()) {
            chars.add(c);
        }
        Collections.shuffle(chars);

        for (char c : chars) {
            UiTheme.RoundedButton tile = new UiTheme.RoundedButton(String.valueOf(c), Color.WHITE, UiTheme.TEXT_DARK);
            tile.setArc(10);
            tile.setBorderColor(UiTheme.CARD_BORDER);
            tile.addActionListener(e -> {
                tile.setEnabled(false);
                tile.setBackground(new Color(0xE2, 0xE8, 0xF0));
                assembledWordLabel.setText(assembledWordLabel.getText() + tile.getText());
            });
            letterButtons.add(tile);
            lettersPanel.add(tile);
        }

        lettersPanel.revalidate();
        lettersPanel.repaint();
    }

    public void resetCurrentInput() {
        assembledWordLabel.setText("");
        feedbackLabel.setForeground(UiTheme.TEXT_MUTED);
        feedbackLabel.setText("Eingabe zurückgesetzt.");
        for (UiTheme.RoundedButton tile : letterButtons) {
            tile.setEnabled(true);
            tile.setBackground(Color.WHITE);
        }
    }

    public boolean checkCurrentAnswer() {
        boolean correct = assembledWordLabel.getText().equalsIgnoreCase(targetWord);
        if (correct) {
            feedbackLabel.setForeground(UiTheme.SUCCESS_GREEN);
            feedbackLabel.setText("Richtig! +10 Punkte.");
        } else {
            feedbackLabel.setForeground(UiTheme.ERROR_RED);
            feedbackLabel.setText("Noch nicht ganz richtig. Versuche es erneut!");
        }
        return correct;
    }

    public void updateScore(int score) {
        statusLabel.setText("Punkte: " + score);
    }

    public JButton getCheckButton() {
        return checkButton;
    }

    public JButton getResetButton() {
        return resetButton;
    }

    public JButton getNextWordButton() {
        return nextWordButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}
