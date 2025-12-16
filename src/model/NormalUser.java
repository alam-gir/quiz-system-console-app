package model;

public class NormalUser extends User {

    public NormalUser(int id, String username, String password) {
        super(id, username, password, Role.USER);
    }

}