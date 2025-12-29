package com.example.project162.Model;

public class UserManager {

    private static UserManager instance;
    private User currentUser;

    private UserManager() {
        // Private constructor to prevent instantiation
    }

    public static synchronized UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }
    ////
    public static synchronized void resetInstance() {
        instance = null;
    }


    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void clearUser() {
        currentUser = null;
    }
}

