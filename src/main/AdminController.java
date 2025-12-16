package main;

import model.*;
import service.FileManager;
import java.util.List;

public class AdminController {

    private FileManager fileManager;

    public AdminController(FileManager fileManager) {
        this.fileManager = fileManager;
    }

    public void dashboard(AuthService authService) {
        while (authService.getCurrentUser() != null) {
            Helper.clear();
            Helper.header("ADMIN DASHBOARD");

            System.out.println("1. View All Users");
            System.out.println("2. View All Questions");
            System.out.println("3. Add Question");
            System.out.println("4. View User Analytics");
            System.out.println("5. View My Profile");
            System.out.println("6. Logout");
            Helper.separator();

            int choice = Helper.readInt("Enter choice: ", 1, 6);

            switch (choice) {
                case 1 -> viewAllUsers();
                case 2 -> viewAllQuestions();
                case 3 -> addQuestion();
                case 4 -> viewUserAnalytics();
                case 5 -> viewProfile(authService);
                case 6 -> {
                    authService.logout();
                    return;
                }
            }
        }
    }

    private void viewAllUsers() {
        Helper.clear();
        Helper.header("ALL USERS");

        List<User> users = fileManager.readUsers();
        for (User u : users) {
            System.out.println("ID: " + u.getId() +
                    " | Username: " + u.getUsername() +
                    " | Role: " + u.getRole());
        }
        Helper.pressEnter();
    }

    private void viewAllQuestions() {
        Helper.clear();
        Helper.header("ALL QUESTIONS");

        List<Question> questions = fileManager.readQuestions();
        for (Question q : questions) {
            System.out.println("ID: " + q.getId() +
                    " | Difficulty: " + q.getDifficulty() +
                    " | Question: " + q.getQuestionText());
        }
        Helper.pressEnter();
    }

    private void addQuestion() {
        Helper.clear();
        Helper.header("ADD QUESTION");

        int diffChoice = Helper.readInt(
                "Select difficulty (1=EASY, 2=MEDIUM, 3=HARD): ", 1, 3);

        Difficulty difficulty = diffChoice == 1 ? Difficulty.EASY
                : diffChoice == 2 ? Difficulty.MEDIUM : Difficulty.HARD;

        String text = Helper.readString("Question: ");
        String a = Helper.readString("Option A: ");
        String b = Helper.readString("Option B: ");
        String c = Helper.readString("Option C: ");
        String d = Helper.readString("Option D: ");
        char correct = Helper.readString("Correct option (A/B/C/D): ").toUpperCase().charAt(0);

        List<Question> questions = fileManager.readQuestions();
        int newId = fileManager.generateNewId("src/data/questions.txt");

        questions.add(new Question(newId, difficulty, text, a, b, c, d, correct));
        fileManager.writeQuestions(questions);

        System.out.println("Question added successfully.");
        Helper.pressEnter();
    }

    private void viewUserAnalytics() {
        Helper.clear();
        Helper.header("USER ANALYTICS");

        int userId = Helper.readInt("Enter User ID: ", 1, Integer.MAX_VALUE);

        User targetUser = null;
        for (User u : fileManager.readUsers()) {
            if (u.getId() == userId) {
                targetUser = u;
                break;
            }
        }

        if (targetUser == null) {
            System.out.println("User not found.");
            Helper.pressEnter();
            return;
        }

        List<QuizResult> results = fileManager.getResultsByUserId(userId);

        System.out.println("User ID   : " + targetUser.getId());
        System.out.println("Username  : " + targetUser.getUsername());
        System.out.println("Role      : " + targetUser.getRole());
        Helper.separator();

        if (results.isEmpty()) {
            System.out.println("No quizzes taken by this user.");
            Helper.pressEnter();
            return;
        }

        System.out.println("Total Quizzes Taken: " + results.size());
        Helper.separator();

        int bestScore = 0;

        System.out.println("Quiz ID | Score | Difficulty");
        System.out.println("-----------------------------");

        for (QuizResult r : results) {
            System.out.println(
                    r.getQuizId() + " | " +
                            r.getScore() + " | " +
                            r.getDifficulty());

            if (r.getScore() > bestScore) {
                bestScore = r.getScore();
            }
        }

        Helper.separator();
        System.out.println("Best Score: " + bestScore);

        Helper.pressEnter();
    }

    private void viewProfile(AuthService authService) {
        Helper.clear();
        Helper.header("MY PROFILE");

        User admin = authService.getCurrentUser();

        System.out.println("User ID  : " + admin.getId());
        System.out.println("Username : " + admin.getUsername());
        System.out.println("Role     : " + admin.getRole());

        Helper.pressEnter();
    }


}
