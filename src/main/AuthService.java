package main;

import model.*;
import service.FileManager;

import java.util.List;

public class AuthService {

    private User currentUser;
    private FileManager fileManager;

    public AuthService() {
        this.fileManager = new FileManager();
    }

    public boolean login(String username, String password) {
        List<User> users = fileManager.readUsers();

        for (User user : users) {
            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                currentUser = user;
                return true;
            }
        }
        return false;
    }

    public boolean register(String username, String password) {
        List<User> users = fileManager.readUsers();

        int newId = fileManager.generateNewId("src/data/users.txt");
        User newUser = new NormalUser(newId, username, password);

        users.add(newUser);
        fileManager.writeUsers(users);

        return true;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
