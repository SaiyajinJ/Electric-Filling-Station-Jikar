package org.example;

public abstract class User {
    private int userID;
    private String username;
    private String passwordHash;

    public User(int userID, String username, String passwordHash) {
        this.userID = userID;
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public void login() {
        System.out.println("User " + username + " logged in.");
    }

    public void logout() {
        System.out.println("User " + username + " logged out.");
    }

    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }
}