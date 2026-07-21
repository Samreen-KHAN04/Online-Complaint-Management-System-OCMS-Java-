package service;

import model.Role;
import model.User;
import repository.UserRepository;
import utility.IDGenerator;
import utility.InputValidator;

import java.util.ArrayList;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Register a new user
     */
    public boolean registerUser(String name,
            String email,
            String password) {

        if (InputValidator.isEmpty(name)) {
            System.out.println("Name cannot be empty.");
            return false;
        }

        if (!InputValidator.isValidEmail(email)) {
            System.out.println("Invalid email format.");
            return false;
        }

        if (!InputValidator.isValidPassword(password)) {
            System.out.println("Password must contain at least 6 characters.");
            return false;
        }

        if (userRepository.emailExists(email)) {
            System.out.println("Email already registered.");
            return false;
        }

        User user = new User(
                IDGenerator.generateUserID(),
                name,
                email,
                password,
                Role.USER);

        userRepository.addUser(user);

        System.out.println("\nUser Registered Successfully!");

        return true;
    }

    /**
     * Login user/admin
     */
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            System.out.println("User not found.");
            return null;
        }

        if (!user.getPassword().equals(password)) {
            System.out.println("Incorrect password.");
            return null;
        }

        return user;
    }

    /**
     * Find user by ID
     */
    public User getUserById(int userId) {

        return userRepository.findById(userId);

    }

    /**
     * Find user by email
     */
    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email);

    }

    /**
     * Check duplicate email
     */
    public boolean emailExists(String email) {

        return userRepository.emailExists(email);

    }

    /**
     * Get all users
     */
    public ArrayList<User> getAllUsers() {

        return userRepository.getAllUsers();

    }

    /**
     * Display all users
     */
    public void displayUsers() {

        ArrayList<User> users = userRepository.getAllUsers();

        if (users.isEmpty()) {

            System.out.println("\nNo users found.");

            return;
        }

        System.out.println("\n==============================================");
        System.out.println("REGISTERED USERS");
        System.out.println("==============================================");

        for (User user : users) {

            System.out.println("User ID : " + user.getUserId());
            System.out.println("Name    : " + user.getName());
            System.out.println("Email   : " + user.getEmail());
            System.out.println("Role    : " + user.getRole());
            System.out.println("----------------------------------------------");

        }

    }

    /**
     * Display profile
     */
    public void displayProfile(User user) {

        System.out.println("\n==============================================");
        System.out.println("USER PROFILE");
        System.out.println("==============================================");

        System.out.println("User ID : " + user.getUserId());
        System.out.println("Name    : " + user.getName());
        System.out.println("Email   : " + user.getEmail());
        System.out.println("Role    : " + user.getRole());

        System.out.println("==============================================");

    }

    /**
     * Check admin
     */
    public boolean isAdmin(User user) {

        return user.getRole() == Role.ADMIN;

    }

    /**
     * Total users
     */
    public int getTotalUsers() {

        return userRepository.getAllUsers().size();

    }

}