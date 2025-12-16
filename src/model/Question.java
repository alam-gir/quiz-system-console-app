package model;

public class Question {

    private int id;
    private Difficulty difficulty;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private char correctOption;

    public Question(int id, Difficulty difficulty, String questionText,
                    String optionA, String optionB, String optionC,
                    String optionD, char correctOption) {
        this.id = id;
        this.difficulty = difficulty;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
    }

    public int getId() {
        return id;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getQuestionText() {
        return questionText;
    }
    
    public String getOptionA() { return optionA; }

    public String getOptionB() { return optionB; }

    public String getOptionC() { return optionC; }
    
    public String getOptionD() { return optionD; }

    public char getCorrectOption() {
        return correctOption;
    }

    public void display() {
        System.out.println(questionText);
        System.out.println("A. " + optionA);
        System.out.println("B. " + optionB);
        System.out.println("C. " + optionC);
        System.out.println("D. " + optionD);
    }
}
