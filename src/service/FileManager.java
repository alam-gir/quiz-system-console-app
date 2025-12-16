package service;

import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String USERS_FILE = "src/data/users.txt";
    private static final String QUESTIONS_FILE = "src/data/questions.txt";
    private static final String SCORES_FILE = "src/data/scores.txt";

    // ---------- USERS ----------

    public List<User> readUsers() {
        List<User> users = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) { // skip header
                    firstLine = false;
                    continue;
                }

                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String username = parts[1];
                String password = parts[2];
                Role role = Role.valueOf(parts[3]);

                if (role == Role.ADMIN) {
                    users.add(new Admin(id, username, password));
                } else {
                    users.add(new NormalUser(id, username, password));
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading users file.");
        }

        return users;
    }

    public void writeUsers(List<User> users) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE))) {

            bw.write("id|username|password|role");
            bw.newLine();

            for (User u : users) {
                bw.write(u.getId() + "|" +
                        u.getUsername() + "|" +
                        u.getPassword() + "|" +
                        u.getRole());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing users file.");
        }
    }

    // ---------- QUESTIONS ----------

    public List<Question> readQuestions() {
        List<Question> questions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(QUESTIONS_FILE))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] p = line.split("\\|");

                int id = Integer.parseInt(p[0]);
                Difficulty difficulty = Difficulty.valueOf(p[1]);
                String questionText = p[2];
                String a = p[3];
                String b = p[4];
                String c = p[5];
                String d = p[6];
                char correct = p[7].charAt(0);

                questions.add(new Question(id, difficulty, questionText, a, b, c, d, correct));
            }

        } catch (IOException e) {
            System.out.println("Error reading questions file.");
        }

        return questions;
    }

    public void writeQuestions(List<Question> questions) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(QUESTIONS_FILE))) {

            bw.write("id|difficulty|question|A|B|C|D|correct");
            bw.newLine();

            for (Question q : questions) {
                bw.write(
                        q.getId() + "|" +
                                q.getDifficulty() + "|" +
                                q.getQuestionText() + "|" +
                                q.getOptionA() + "|" +
                                q.getOptionB() + "|" +
                                q.getOptionC() + "|" +
                                q.getOptionD() + "|" +
                                q.getCorrectOption());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing questions file.");
        }
    }

    public List<QuizResult> readScores() {
        List<QuizResult> results = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(SCORES_FILE))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] p = line.split("\\|");

                int quizId = Integer.parseInt(p[0]);
                int userId = Integer.parseInt(p[1]);
                int score = Integer.parseInt(p[2]);
                Difficulty difficulty = Difficulty.valueOf(p[3]);

                results.add(new QuizResult(quizId, userId, score, difficulty));
            }

        } catch (IOException e) {
            System.out.println("Error reading scores file.");
        }

        return results;
    }

    public void writeScore(QuizResult result) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SCORES_FILE, true))) {

            bw.write(result.getQuizId() + "|" +
                    result.getUserId() + "|" +
                    result.getScore() + "|" +
                    result.getDifficulty());
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error writing scores file.");
        }
    }

    public int generateNewId(String filePath) {
        int lastId = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split("\\|");
                lastId = Integer.parseInt(parts[0]);
            }

        } catch (IOException e) {
            return 1;
        }

        return lastId + 1;
    }

    public List<QuizResult> getResultsByUserId(int userId) {
    List<QuizResult> allResults = readScores();
    List<QuizResult> userResults = new ArrayList<>();

    for (QuizResult result : allResults) {
        if (result.getUserId() == userId) {
            userResults.add(result);
        }
    }
    return userResults;
}

}
