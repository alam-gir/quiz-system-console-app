package service;

import model.Difficulty;
import model.Question;
import main.Helper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Quiz {

    private static final int TOTAL_QUESTIONS = 10;

    private List<Question> questions;
    private Difficulty difficulty;

    public Quiz(List<Question> allQuestions, Difficulty difficulty) {
        this.difficulty = difficulty;
        this.questions = new ArrayList<>();

        // filter questions by difficulty
        for (Question q : allQuestions) {
            if (q.getDifficulty() == difficulty) {
                questions.add(q);
            }
        }
    }

    public int start() {
        if (questions.isEmpty()) {
            System.out.println("No questions available for this difficulty.");
            Helper.pressEnter();
            return 0;
        }

        // randomize questions
        Collections.shuffle(questions);

        int score = 0;
        int limit = Math.min(TOTAL_QUESTIONS, questions.size());

        for (int i = 0; i < limit; i++) {
            Helper.clear();
            Helper.header("QUESTION " + (i + 1) + " / " + limit);

            Question q = questions.get(i);
            q.display();

            char answer = readAnswer();

            if (Character.toUpperCase(answer) == q.getCorrectOption()) {
                score++;
            }
        }

        return score;
    }

    private char readAnswer() {
        while (true) {
            String input = Helper.readString("Your answer (A/B/C/D): ");
            if (input.length() == 1) {
                char c = Character.toUpperCase(input.charAt(0));
                if (c == 'A' || c == 'B' || c == 'C' || c == 'D') {
                    return c;
                }
            }
            System.out.println("Invalid choice. Try again.");
        }
    }
}
