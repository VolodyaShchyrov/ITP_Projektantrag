package view;

import model.Word;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

/**
 * Active quiz screen (M-02) with category, lives, score, 15s countdown bar,
 * question card, 4 answer buttons (A-D), and a cancel button.
 */
public class QuizView extends JPanel {
    private final JLabel categoryLabel;
    private final JLabel livesLabel;
    private final JLabel scoreLabel;
    private final JLabel timerLabel;
    private final JProgressBar timerBar;

    private final JLabel questionCounterLabel;
    private final JLabel questionTextLabel;
    private final UiTheme.RoundedButton[] optionButtons = new UiTheme.RoundedButton[4];
    private final UiTheme.RoundedButton cancelButton;

    public QuizView() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UiTheme.SURFACE_BG);

        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.setOpaque(false);

        JPanel infoBar = new JPanel(new GridLayout(1, 4, 8, 0));
        infoBar.setBackground(UiTheme.INFO_BAR_BG);
        infoBar.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        categoryLabel = new JLabel("Kategorie: -");
        categoryLabel.setFont(UiTheme.BODY_FONT);
        categoryLabel.setForeground(UiTheme.TEXT_DARK);

        livesLabel = new JLabel("Leben: ♥ ♥ ♥", SwingConstants.CENTER);
        livesLabel.setFont(UiTheme.BOLD_BODY_FONT);
        livesLabel.setForeground(UiTheme.ERROR_RED);

        scoreLabel = new JLabel("Punkte: 0", SwingConstants.CENTER);
        scoreLabel.setFont(UiTheme.BOLD_BODY_FONT);
        scoreLabel.setForeground(UiTheme.TEXT_DARK);

        timerLabel = new JLabel("⏱ 15s", SwingConstants.RIGHT);
        timerLabel.setFont(UiTheme.BOLD_BODY_FONT);
        timerLabel.setForeground(new Color(0xD9, 0x77, 0x06));

        infoBar.add(categoryLabel);
        infoBar.add(livesLabel);
        infoBar.add(scoreLabel);
        infoBar.add(timerLabel);

        timerBar = new JProgressBar(0, 15);
        timerBar.setValue(15);
        timerBar.setBorderPainted(false);
        timerBar.setForeground(UiTheme.ACTION_BLUE);
        timerBar.setBackground(new Color(0xCB, 0xD5, 0xE1));

        topWrapper.add(infoBar, BorderLayout.CENTER);
        topWrapper.add(timerBar, BorderLayout.SOUTH);

        JPanel bodyPanel = new JPanel(new BorderLayout(0, 16));
        bodyPanel.setOpaque(false);
        bodyPanel.setBorder(BorderFactory.createEmptyBorder(6, 36, 16, 36));

        UiTheme.RoundedPanel questionCard = new UiTheme.RoundedPanel(18, new Color(0xF8, 0xFA, 0xFC), UiTheme.CARD_BORDER);
        questionCard.setLayout(new BorderLayout(0, 8));
        questionCard.setBorder(BorderFactory.createEmptyBorder(16, 20, 18, 20));

        questionCounterLabel = new JLabel("Frage 1 von 10:");
        questionCounterLabel.setFont(UiTheme.BODY_FONT);
        questionCounterLabel.setForeground(UiTheme.TEXT_MUTED);

        questionTextLabel = new JLabel("<html>Begriff</html>");
        questionTextLabel.setFont(UiTheme.QUESTION_FONT);
        questionTextLabel.setForeground(UiTheme.TEXT_DARK);

        questionCard.add(questionCounterLabel, BorderLayout.NORTH);
        questionCard.add(questionTextLabel, BorderLayout.CENTER);

        JPanel optionsGrid = new JPanel(new GridLayout(2, 2, 18, 14));
        optionsGrid.setOpaque(false);

        for (int i = 0; i < optionButtons.length; i++) {
            UiTheme.RoundedButton btn = new UiTheme.RoundedButton("", Color.WHITE, UiTheme.TEXT_DARK);
            btn.setFont(UiTheme.BODY_FONT);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setArc(16);
            btn.setBorderColor(UiTheme.CARD_BORDER);
            optionButtons[i] = btn;
            optionsGrid.add(btn);
        }

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        cancelButton = new UiTheme.RoundedButton("Abbrechen", new Color(0xF1, 0xF5, 0xF9), UiTheme.TEXT_MUTED);
        cancelButton.setArc(12);
        cancelButton.setBorderColor(UiTheme.CARD_BORDER);
        bottomBar.add(cancelButton);

        bodyPanel.add(questionCard, BorderLayout.NORTH);
        bodyPanel.add(optionsGrid, BorderLayout.CENTER);
        bodyPanel.add(bottomBar, BorderLayout.SOUTH);

        add(topWrapper, BorderLayout.NORTH);
        add(bodyPanel, BorderLayout.CENTER);
    }

    public void updateHeader(String category, int lives, int score) {
        categoryLabel.setText("Kategorie: " + category);
        StringBuilder hearts = new StringBuilder("Leben: ");
        for (int i = 0; i < 3; i++) {
            hearts.append(i < lives ? "♥ " : "♡ ");
        }
        livesLabel.setText(hearts.toString().trim());
        scoreLabel.setText("Punkte: " + score);
    }

    public void updateTimer(int remainingSeconds) {
        timerLabel.setText(String.format("⏱ %02ds", remainingSeconds));
        timerBar.setValue(remainingSeconds);
    }

    public void displayQuestion(int questionNumber, int totalQuestions, Word question, List<Word> options) {
        questionCounterLabel.setText("Frage " + questionNumber + " von " + totalQuestions + ":");
        questionTextLabel.setText("<html>Welche Definition passt zu: <b>" + escapeHtml(question.getTerm()) + "</b>?</html>");

        char[] letters = {'A', 'B', 'C', 'D'};
        for (int i = 0; i < optionButtons.length; i++) {
            UiTheme.RoundedButton btn = optionButtons[i];
            if (i < options.size()) {
                btn.setVisible(true);
                btn.setEnabled(true);
                btn.setBackground(Color.WHITE);
                btn.setForeground(UiTheme.TEXT_DARK);
                btn.setBorderColor(UiTheme.CARD_BORDER);
                btn.setText("<html><b>" + letters[i] + ")</b> " + escapeHtml(options.get(i).getDefinition()) + "</html>");
            } else {
                btn.setVisible(false);
            }
        }
    }

    public void showAnswerFeedback(int chosenIndex, int correctIndex) {
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setEnabled(false);
            if (i == correctIndex) {
                optionButtons[i].setBackground(UiTheme.SUCCESS_GREEN);
                optionButtons[i].setForeground(Color.WHITE);
                optionButtons[i].setBorderColor(UiTheme.SUCCESS_GREEN);
            } else if (i == chosenIndex) {
                optionButtons[i].setBackground(UiTheme.ERROR_RED);
                optionButtons[i].setForeground(Color.WHITE);
                optionButtons[i].setBorderColor(UiTheme.ERROR_RED);
            }
        }
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public JButton[] getOptionButtons() {
        return optionButtons;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }
}
