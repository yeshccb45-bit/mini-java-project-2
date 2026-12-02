package service;

import java.util.ArrayList;
import model.User;

public class UserService {
    private ArrayList<User> users = new ArrayList<User>();

    public void addUser(User user) {
        for (User existingUser : users) {
            if (existingUser.getUserId() == user.getUserId()) {
                System.out.println("User ID already exists!");
                return;
            }
        }
        users.add(user);
        System.out.println("User added successfully!");
    }

    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }
        System.out.println("\n----- USER LIST -----");
        for (User user : users) {
            user.displayUser();
        }
    }

    public User searchUser(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }

    public void updateUser(int userId, String name, String email) {
        User user = searchUser(userId);
        if (user != null) {
            user.setName(name);
            user.setEmail(email);
            System.out.println("User updated successfully!");
        } else {
            System.out.println("User not found!");
        }
    }

    public void deleteUser(int userId) {
        User user = searchUser(userId);
        if (user != null) {
            users.remove(user);
            System.out.println("User deleted successfully!");
        } else {
            System.out.println("User not found!");
        }
    }
}
