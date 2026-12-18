package view;

import model.Word;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

/**
 * Result summary screen (M-03) showing total score, accuracy, remaining lives,
 * error analysis with hints, and the Duolingo partner recommendation banner.
 */
public class ResultView extends JPanel {
    private final JLabel scoreLabel;
    private final JLabel accuracyLabel;
    private final JLabel livesLabel;
    private final JLabel mistakesLabel;
    private final UiTheme.RoundedPanel duolingoBanner;
    private final UiTheme.RoundedButton duolingoButton;
    private final UiTheme.RoundedButton playAgainButton;
    private final UiTheme.RoundedButton mainMenuButton;

    public ResultView() {
        setLayout(new BorderLayout(0, 12));
        setBackground(UiTheme.SURFACE_BG);
        setBorder(BorderFactory.createEmptyBorder(14, 34, 16, 34));

        JLabel titleLabel = new JLabel("Quiz abgeschlossen!", SwingConstants.CENTER);
        titleLabel.setFont(UiTheme.font(22f));
        titleLabel.setForeground(UiTheme.SUCCESS_GREEN);

        JPanel cardsStack = new JPanel(new GridLayout(3, 1, 0, 10));
        cardsStack.setOpaque(false);

        // 1. Score Summary Box
        UiTheme.RoundedPanel summaryBox = new UiTheme.RoundedPanel(16, new Color(0xEC, 0xFD, 0xF5), new Color(0x6E, 0xE7, 0xB7));
        summaryBox.setLayout(new GridLayout(3, 1, 0, 4));
        summaryBox.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel summaryHeading = new JLabel("Ergebnis-Zusammenfassung:");
        summaryHeading.setFont(UiTheme.BOLD_BODY_FONT);
        summaryHeading.setForeground(UiTheme.SUCCESS_GREEN);

        JPanel statsRow = new JPanel(new GridLayout(1, 2));
        statsRow.setOpaque(false);
        scoreLabel = new JLabel("Gesamtpunktzahl: 0 Punkte");
        scoreLabel.setFont(UiTheme.font(15f));
        scoreLabel.setForeground(UiTheme.TEXT_DARK);

        accuracyLabel = new JLabel("Richtig beantwortet: 0 / 0 (0%)");
        accuracyLabel.setFont(UiTheme.font(15f));
        accuracyLabel.setForeground(UiTheme.TEXT_DARK);
        statsRow.add(scoreLabel);
        statsRow.add(accuracyLabel);

        livesLabel = new JLabel("Verbleibende Leben: ♥ ♥ ♥");
        livesLabel.setFont(UiTheme.BODY_FONT);
        livesLabel.setForeground(UiTheme.ERROR_RED);

        summaryBox.add(summaryHeading);
        summaryBox.add(statsRow);
        summaryBox.add(livesLabel);

        // 2. Error Analysis Box
        UiTheme.RoundedPanel errorBox = new UiTheme.RoundedPanel(16, new Color(0xFF, 0xFB, 0xEB), new Color(0xFC, 0xD3, 0x4D));
        errorBox.setLayout(new BorderLayout(0, 4));
        errorBox.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JLabel errorHeading = new JLabel("Fehleranalyse & Lernhinweis:");
        errorHeading.setFont(UiTheme.BOLD_BODY_FONT);
        errorHeading.setForeground(new Color(0xB4, 0x53, 0x09));

        mistakesLabel = new JLabel("<html>Keine Fehler! Hervorragende Leistung.</html>");
        mistakesLabel.setFont(UiTheme.font(13f));
        mistakesLabel.setForeground(UiTheme.TEXT_DARK);

        JScrollPane mistakeScroll = new JScrollPane(mistakesLabel);
        mistakeScroll.setBorder(null);
        mistakeScroll.setOpaque(false);
        mistakeScroll.getViewport().setOpaque(false);

        errorBox.add(errorHeading, BorderLayout.NORTH);
        errorBox.add(mistakeScroll, BorderLayout.CENTER);

        // 3. Duolingo Partner Banner
        duolingoBanner = new UiTheme.RoundedPanel(16, UiTheme.DUOLINGO_GREEN, UiTheme.DUOLINGO_GREEN);
        duolingoBanner.setLayout(new BorderLayout(14, 0));
        duolingoBanner.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));

        JPanel duoText = new JPanel(new GridLayout(2, 1, 0, 2));
        duoText.setOpaque(false);
        JLabel duoTitle = new JLabel("Duolingo Partner-Tipp:");
        duoTitle.setFont(UiTheme.font(15f));
        duoTitle.setForeground(Color.WHITE);
        JLabel duoSub = new JLabel("Möchtest du dein Englisch für die IT vertiefen? Jetzt kostenlos üben!");
        duoSub.setFont(UiTheme.font(13f));
        duoSub.setForeground(Color.WHITE);
        duoText.add(duoTitle);
        duoText.add(duoSub);

        duolingoButton = new UiTheme.RoundedButton("Zu Duolingo →", Color.WHITE, UiTheme.DUOLINGO_GREEN);
        duolingoButton.setArc(14);

        duolingoBanner.add(duoText, BorderLayout.CENTER);
        duolingoBanner.add(duolingoButton, BorderLayout.EAST);

        cardsStack.add(summaryBox);
        cardsStack.add(errorBox);
        cardsStack.add(duolingoBanner);

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        actionsPanel.setOpaque(false);
        playAgainButton = new UiTheme.RoundedButton("Erneut spielen", UiTheme.ACTION_BLUE, Color.WHITE);
        playAgainButton.setArc(12);
        mainMenuButton = new UiTheme.RoundedButton("Hauptmenü", new Color(0xE2, 0xE8, 0xF0), UiTheme.TEXT_DARK);
        mainMenuButton.setArc(12);
        mainMenuButton.setBorderColor(UiTheme.CARD_BORDER);

        actionsPanel.add(playAgainButton);
        actionsPanel.add(mainMenuButton);

        add(titleLabel, BorderLayout.NORTH);
        add(cardsStack, BorderLayout.CENTER);
        add(actionsPanel, BorderLayout.SOUTH);
    }

    public void displayResults(int score, int correctCount, int totalQuestions, int accuracyPercent, int lives, List<Word> wrongAnswers) {
        scoreLabel.setText("Gesamtpunktzahl: " + score + " Punkte");
        accuracyLabel.setText("Richtig beantwortet: " + correctCount + " / " + totalQuestions + " (" + accuracyPercent + "%)");

        StringBuilder hearts = new StringBuilder("Verbleibende Leben: ");
        for (int i = 0; i < 3; i++) {
            hearts.append(i < lives ? "♥ " : "♡ ");
        }
        livesLabel.setText(hearts.toString().trim());

        if (wrongAnswers.isEmpty()) {
            mistakesLabel.setText("<html>Keine Fehler! Hervorragende Leistung.</html>");
        } else {
            StringBuilder html = new StringBuilder("<html>");
            for (Word w : wrongAnswers) {
                html.append("• <b>").append(w.getTerm()).append("</b>: ").append(w.getDefinition())
                        .append("<br>&nbsp;&nbsp;<i>Hinweis: ").append(w.getHint()).append("</i><br>");
            }
            html.append("</html>");
            mistakesLabel.setText(html.toString());
        }

        // Requirement A-10: show Duolingo banner when score >= 15
        duolingoBanner.setVisible(score >= 15);
    }

    public JButton getDuolingoButton() {
        return duolingoButton;
    }

    public JButton getPlayAgainButton() {
        return playAgainButton;
    }

    public JButton getMainMenuButton() {
        return mainMenuButton;
    }
}
