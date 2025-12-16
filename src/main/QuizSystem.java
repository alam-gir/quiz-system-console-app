package main;

import model.*;

public class QuizSystem {

    private AuthService authService = new AuthService();
    private AdminController adminController;
    private UserController userController;

    public QuizSystem() {
        var fileManager = new service.FileManager();
        adminController = new AdminController(fileManager);
        userController = new UserController(fileManager);
    }

    public static void main(String[] args) {
        new QuizSystem().start();
    }

    public void start() {
        while (true) {
            Helper.clear();
            Helper.header("ONLINE QUIZ MANAGEMENT SYSTEM");

            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            Helper.separator();

            int choice = Helper.readInt("Enter choice: ", 1, 3);

            switch (choice) {
                case 1 -> handleLogin();
                case 2 -> handleRegister();
                case 3 -> { return; }
            }
        }
    }

    private void handleLogin() {
        String username = Helper.readString("Username: ");
        String password = Helper.readString("Password: ");

        if (!authService.login(username, password)) {
            System.out.println("Invalid credentials.");
            Helper.pressEnter();
            return;
        }

        if (authService.getCurrentUser().getRole() == Role.ADMIN) {
            adminController.dashboard(authService);
        } else {
            userController.dashboard(authService);
        }
    }

    private void handleRegister() {
        String username = Helper.readString("Username: ");
        String password = Helper.readString("Password: ");
        authService.register(username, password);
        System.out.println("Registration successful.");
        Helper.pressEnter();
    }
}
