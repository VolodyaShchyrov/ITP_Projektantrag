package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Tracks the state of an active quiz session, including score, remaining lives,
 * current question, answer options, and wrong answers for the result summary.
 */
public class GameSession {
    public static final int MAX_LIVES = 3;
    public static final int QUESTION_TIME_SECONDS = 15;
    public static final int BASE_POINTS = 10;

    private final Random random = new Random();
    private List<Word> questions = new ArrayList<>();
    private List<Word> currentOptions = new ArrayList<>();
    private final List<Word> wrongAnswers = new ArrayList<>();

    private int currentIndex;
    private int score;
    private int lives;
    private int correctCount;
    private int bestScore;

    public void startNewSession(List<Word> catalogWords) {
        this.questions = new ArrayList<>(catalogWords);
        Collections.shuffle(this.questions, random);
        if (this.questions.size() > 10) {
            this.questions = new ArrayList<>(this.questions.subList(0, 10));
        }
        this.wrongAnswers.clear();
        this.currentIndex = 0;
        this.score = 0;
        this.lives = MAX_LIVES;
        this.correctCount = 0;
        prepareCurrentOptions(catalogWords);
    }

    /**
     * Builds 4 shuffled answer options for the current question (1 correct + 3 distractors).
     */
    public void prepareCurrentOptions(List<Word> catalogWords) {
        currentOptions.clear();
        Word current = getCurrentWord();
        if (current == null) {
            return;
        }
        currentOptions.add(current);
        List<Word> pool = new ArrayList<>(catalogWords);
        pool.remove(current);
        Collections.shuffle(pool, random);
        for (int i = 0; i < Math.min(3, pool.size()); i++) {
            currentOptions.add(pool.get(i));
        }
        Collections.shuffle(currentOptions, random);
    }

    public Word getCurrentWord() {
        if (currentIndex < 0 || currentIndex >= questions.size()) {
            return null;
        }
        return questions.get(currentIndex);
    }

    public List<Word> getCurrentOptions() {
        return Collections.unmodifiableList(currentOptions);
    }

    /**
     * Evaluates the selected option index, updates score/lives, and records mistakes.
     *
     * @return true if the selected option matches the current word
     */
    public boolean submitAnswer(int optionIndex, int remainingSeconds) {
        Word current = getCurrentWord();
        if (current == null || optionIndex < 0 || optionIndex >= currentOptions.size()) {
            return false;
        }
        Word chosen = currentOptions.get(optionIndex);
        boolean correct = chosen.equals(current);
        if (correct) {
            correctCount++;
            score += BASE_POINTS + Math.max(0, remainingSeconds);
            if (score > bestScore) {
                bestScore = score;
            }
        } else {
            recordMistake(current);
        }
        return correct;
    }

    public void handleTimeout() {
        Word current = getCurrentWord();
        if (current != null) {
            recordMistake(current);
        }
    }

    private void recordMistake(Word word) {
        lives = Math.max(0, lives - 1);
        if (!wrongAnswers.contains(word)) {
            wrongAnswers.add(word);
        }
    }

    public boolean advanceQuestion(List<Word> catalogWords) {
        currentIndex++;
        if (isFinished()) {
            return false;
        }
        prepareCurrentOptions(catalogWords);
        return true;
    }

    public boolean isFinished() {
        return lives <= 0 || currentIndex >= questions.size();
    }

    public int getCorrectOptionIndex() {
        Word current = getCurrentWord();
        return current == null ? -1 : currentOptions.indexOf(current);
    }

    public int getCurrentQuestionNumber() {
        return Math.min(currentIndex + 1, Math.max(1, questions.size()));
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public int getAccuracyPercent() {
        if (questions.isEmpty()) {
            return 0;
        }
        return (int) Math.round((correctCount * 100.0) / questions.size());
    }

    public List<Word> getWrongAnswers() {
        return Collections.unmodifiableList(wrongAnswers);
    }

    public int getBestScore() {
        return bestScore;
    }
}
