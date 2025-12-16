package main;

import model.*;
import service.FileManager;
import service.Quiz;
import java.util.List;

public class UserController {

    private FileManager fileManager;

    public UserController(FileManager fileManager) {
        this.fileManager = fileManager;
    }

    public void dashboard(AuthService authService) {
        while (authService.getCurrentUser() != null) {
            Helper.clear();
            Helper.header("USER DASHBOARD");

            System.out.println("1. Start Quiz");
            System.out.println("2. View My Dashboard");
            System.out.println("3. View Profile");
            System.out.println("4. Logout");
            Helper.separator();

            int choice = Helper.readInt("Enter choice: ", 1, 4);

            switch (choice) {
                case 1 -> startQuiz(authService);
                case 2 -> viewUserDashboard(authService);
                case 3 -> viewProfile(authService);
                case 4 -> {
                    authService.logout();
                    return;
                }
            }
        }
    }

    private void startQuiz(AuthService authService) {
        Helper.clear();
        Helper.header("START QUIZ");

        int diffChoice = Helper.readInt(
                "Select difficulty (1=EASY, 2=MEDIUM, 3=HARD): ", 1, 4);

        Difficulty difficulty = diffChoice == 1 ? Difficulty.EASY :
                                diffChoice == 2 ? Difficulty.MEDIUM :
                                Difficulty.HARD;

        Quiz quiz = new Quiz(fileManager.readQuestions(), difficulty);
        int score = quiz.start();

        User user = authService.getCurrentUser();
        int quizId = fileManager.generateNewId("src/data/scores.txt");

        fileManager.writeScore(new QuizResult(
                quizId, user.getId(), score, difficulty
        ));

        System.out.println("\nQuiz completed!");
        System.out.println("Quiz ID   : " + quizId);
        System.out.println("Score     : " + score);
        System.out.println("Difficulty: " + difficulty);

        Helper.pressEnter();
    }

    private void viewUserDashboard(AuthService authService) {
        Helper.clear();
        Helper.header("MY QUIZ DASHBOARD");

        User user = authService.getCurrentUser();
        List<QuizResult> results = fileManager.getResultsByUserId(user.getId());

        if (results.isEmpty()) {
            System.out.println("No quizzes taken yet.");
            Helper.pressEnter();
            return;
        }

        System.out.println("Total quizzes taken: " + results.size());
        Helper.separator();

        System.out.println("Quiz ID | Score | Difficulty");
        System.out.println("-----------------------------");
        for (QuizResult r : results) {
            System.out.println(r.getQuizId() + " | " +
                               r.getScore() + " | " +
                               r.getDifficulty());
        }

        Helper.pressEnter();
    }

    private void viewProfile(AuthService authService) {
        Helper.clear();
        Helper.header("MY PROFILE");

        User user = authService.getCurrentUser();

        System.out.println("User ID  : " + user.getId());
        System.out.println("Username : " + user.getUsername());
        System.out.println("Role     : " + user.getRole());

        int quizCount = fileManager.getResultsByUserId(user.getId()).size();
        System.out.println("Total Quizzes Taken : " + quizCount);

        Helper.pressEnter();
    }

}
