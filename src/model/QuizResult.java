package model;

public class QuizResult {

    private int quizId;
    private int userId;
    private int score;
    private Difficulty difficulty;

    public QuizResult(int quizId, int userId, int score, Difficulty difficulty) {
        this.quizId = quizId;
        this.userId = userId;
        this.score = score;
        this.difficulty = difficulty;
    }

    public int getQuizId() {
        return quizId;
    }

    public int getUserId() {
        return userId;
    }

    public int getScore() {
        return score;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
}
