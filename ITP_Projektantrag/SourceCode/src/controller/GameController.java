package controller;

import model.Dictionary;
import model.GameSession;
import model.Word;
import view.GameView;
import view.MainFrame;
import view.ManagementView;
import view.MenuView;
import view.QuizView;
import view.ResultView;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import java.awt.Desktop;
import java.net.URI;
import java.util.List;

/**
 * Central MVC controller wiring all UI button actions, timers, and navigation
 * between MainFrame views and the Model (Dictionary & GameSession).
 */
public class GameController {
    private static final String DUOLINGO_URL = "https://www.duolingo.com";

    private final Dictionary dictionary;
    private final GameSession session;
    private final MainFrame mainFrame;

    private Timer countdownTimer;
    private Timer feedbackTimer;
    private int remainingSeconds;
    private boolean timerEnabled = true;

    private int gameModeScore = 0;
    private int gameWordIndex = 0;

    public GameController(Dictionary dictionary, GameSession session, MainFrame mainFrame) {
        this.dictionary = dictionary;
        this.session = session;
        this.mainFrame = mainFrame;

        initMenuListeners();
        initQuizListeners();
        initGameListeners();
        initManagementListeners();
        initResultListeners();
        initHeaderListeners();

        refreshMenuCategory();
    }

    private void initHeaderListeners() {
        mainFrame.getHighscoreButton().addActionListener(e ->
                JOptionPane.showMessageDialog(
                        mainFrame,
                        "Aktueller Bestwert dieser Sitzung: " + session.getBestScore() + " Punkte\n"
                                + "Aktive Kategorie: " + dictionary.getActiveCategory(),
                        "Highscore (Sitzung)",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        mainFrame.getSettingsButton().addActionListener(e -> {
            String[] options = {timerEnabled ? "15s-Timer deaktivieren" : "15s-Timer aktivieren", "Schließen"};
            int choice = JOptionPane.showOptionDialog(
                    mainFrame,
                    "Countdown-Timer im Quiz: " + (timerEnabled ? "Aktiv (15 Sekunden)" : "Deaktiviert"),
                    "Einstellungen",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[1]
            );
            if (choice == 0) {
                timerEnabled = !timerEnabled;
            }
        });
    }

    private void initMenuListeners() {
        MenuView menu = mainFrame.getMenuView();
        menu.getQuizButton().addActionListener(e -> startQuiz());
        menu.getGameButton().addActionListener(e -> startWordGame());
        menu.getManagementButton().addActionListener(e -> openManagement());
    }

    private void initQuizListeners() {
        QuizView quiz = mainFrame.getQuizView();
        JButton[] optionButtons = quiz.getOptionButtons();
        for (int i = 0; i < optionButtons.length; i++) {
            final int index = i;
            optionButtons[i].addActionListener(e -> handleQuizAnswer(index));
        }

        quiz.getCancelButton().addActionListener(e -> {
            stopTimers();
            int confirm = JOptionPane.showConfirmDialog(
                    mainFrame,
                    "Möchtest du das laufende Quiz wirklich abbrechen?",
                    "Quiz abbrechen",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                mainFrame.showCard(MainFrame.CARD_MENU);
            } else {
                startQuestionTimer();
            }
        });
    }

    private void initGameListeners() {
        GameView game = mainFrame.getGameView();
        game.getCheckButton().addActionListener(e -> {
            if (game.checkCurrentAnswer()) {
                gameModeScore += 10;
                game.updateScore(gameModeScore);
            }
        });
        game.getResetButton().addActionListener(e -> game.resetCurrentInput());
        game.getNextWordButton().addActionListener(e -> {
            gameWordIndex++;
            loadCurrentGamePuzzle();
        });
        game.getBackButton().addActionListener(e -> mainFrame.showCard(MainFrame.CARD_MENU));
    }

    private void initManagementListeners() {
        ManagementView mgmt = mainFrame.getManagementView();
        mgmt.getCategoryCombo().addActionListener(e -> {
            Object selected = mgmt.getCategoryCombo().getSelectedItem();
            if (selected != null) {
                dictionary.setActiveCategory(selected.toString());
                mgmt.setWords(dictionary.getActiveWords());
                refreshMenuCategory();
                mgmt.setStatus("Kategorie gewechselt zu: " + selected, false);
            }
        });

        mgmt.getAddWordButton().addActionListener(e -> {
            boolean added = dictionary.addWordToActiveCatalog(
                    mgmt.getTermInput(),
                    mgmt.getDefinitionInput(),
                    null
            );
            if (added) {
                mgmt.setWords(dictionary.getActiveWords());
                mgmt.clearInputs();
                mgmt.setStatus("Begriff im Arbeitsspeicher hinzugefügt.", false);
            } else {
                mgmt.setStatus("Bitte sowohl Begriff als auch Definition eingeben.", true);
            }
        });

        mgmt.getBackButton().addActionListener(e -> mainFrame.showCard(MainFrame.CARD_MENU));
    }

    private void initResultListeners() {
        ResultView result = mainFrame.getResultView();
        result.getPlayAgainButton().addActionListener(e -> startQuiz());
        result.getMainMenuButton().addActionListener(e -> mainFrame.showCard(MainFrame.CARD_MENU));
        result.getDuolingoButton().addActionListener(e -> openDuolingo());
    }

    private void startQuiz() {
        stopTimers();
        List<Word> words = dictionary.getActiveWords();
        if (words.size() < 4) {
            JOptionPane.showMessageDialog(
                    mainFrame,
                    "Für das Quiz werden mindestens 4 Begriffe im aktiven Katalog benötigt.",
                    "Zu wenige Begriffe",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        session.startNewSession(words);
        mainFrame.showCard(MainFrame.CARD_QUIZ);
        showCurrentQuestion();
    }

    private void showCurrentQuestion() {
        Word current = session.getCurrentWord();
        if (current == null || session.isFinished()) {
            finishQuiz();
            return;
        }
        QuizView quiz = mainFrame.getQuizView();
        quiz.updateHeader(dictionary.getActiveCategory(), session.getLives(), session.getScore());
        quiz.displayQuestion(
                session.getCurrentQuestionNumber(),
                session.getTotalQuestions(),
                current,
                session.getCurrentOptions()
        );
        remainingSeconds = GameSession.QUESTION_TIME_SECONDS;
        quiz.updateTimer(remainingSeconds);
        startQuestionTimer();
    }

    private void startQuestionTimer() {
        stopTimers();
        if (!timerEnabled) {
            return;
        }
        countdownTimer = new Timer(1000, e -> {
            remainingSeconds--;
            mainFrame.getQuizView().updateTimer(Math.max(0, remainingSeconds));
            if (remainingSeconds <= 0) {
                countdownTimer.stop();
                handleQuizTimeout();
            }
        });
        countdownTimer.start();
    }

    private void handleQuizAnswer(int chosenIndex) {
        stopTimers();
        int correctIndex = session.getCorrectOptionIndex();
        session.submitAnswer(chosenIndex, timerEnabled ? remainingSeconds : 0);

        QuizView quiz = mainFrame.getQuizView();
        quiz.updateHeader(dictionary.getActiveCategory(), session.getLives(), session.getScore());
        quiz.showAnswerFeedback(chosenIndex, correctIndex);

        scheduleNextQuestion();
    }

    private void handleQuizTimeout() {
        int correctIndex = session.getCorrectOptionIndex();
        session.handleTimeout();

        QuizView quiz = mainFrame.getQuizView();
        quiz.updateHeader(dictionary.getActiveCategory(), session.getLives(), session.getScore());
        quiz.showAnswerFeedback(-1, correctIndex);

        scheduleNextQuestion();
    }

    private void scheduleNextQuestion() {
        feedbackTimer = new Timer(1500, e -> {
            feedbackTimer.stop();
            if (session.advanceQuestion(dictionary.getActiveWords())) {
                showCurrentQuestion();
            } else {
                finishQuiz();
            }
        });
        feedbackTimer.setRepeats(false);
        feedbackTimer.start();
    }

    private void finishQuiz() {
        stopTimers();
        mainFrame.getResultView().displayResults(
                session.getScore(),
                session.getCorrectCount(),
                session.getTotalQuestions(),
                session.getAccuracyPercent(),
                session.getLives(),
                session.getWrongAnswers()
        );
        mainFrame.showCard(MainFrame.CARD_RESULT);
    }

    private void startWordGame() {
        gameWordIndex = 0;
        loadCurrentGamePuzzle();
        mainFrame.showCard(MainFrame.CARD_GAME);
    }

    private void loadCurrentGamePuzzle() {
        List<Word> words = dictionary.getActiveWords();
        if (words.isEmpty()) {
            return;
        }
        Word word = words.get(gameWordIndex % words.size());
        mainFrame.getGameView().loadPuzzle(word.getTerm(), word.getDefinition(), gameModeScore);
    }

    private void openManagement() {
        ManagementView mgmt = mainFrame.getManagementView();
        mgmt.setCategories(dictionary.getAvailableCategories(), dictionary.getActiveCategory());
        mgmt.setWords(dictionary.getActiveWords());
        mainFrame.showCard(MainFrame.CARD_MANAGEMENT);
    }

    private void refreshMenuCategory() {
        mainFrame.getMenuView().setActiveCategoryText(dictionary.getActiveCategory());
    }

    private void openDuolingo() {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(DUOLINGO_URL));
                return;
            }
        } catch (Exception ignored) {
            // Fall through to informative dialog when browser launch is unavailable.
        }
        JOptionPane.showMessageDialog(
                mainFrame,
                "Bitte öffne im Browser: " + DUOLINGO_URL,
                "Duolingo",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void stopTimers() {
        if (countdownTimer != null && countdownTimer.isRunning()) {
            countdownTimer.stop();
        }
        if (feedbackTimer != null && feedbackTimer.isRunning()) {
            feedbackTimer.stop();
        }
    }
}
