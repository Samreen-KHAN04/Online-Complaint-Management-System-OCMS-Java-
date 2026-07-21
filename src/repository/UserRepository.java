package repository;

import model.Role;
import model.User;
import utility.FileManager;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private static final String FILE = "data/users.txt";

    private final ArrayList<User> users = new ArrayList<>();

    public UserRepository() {
        loadUsers();

        if (findByEmail("admin@gmail.com") == null) {
            users.add(new User(
                    1000,
                    "Administrator",
                    "admin@gmail.com",
                    "admin123",
                    Role.ADMIN));
            saveUsers();
        }
    }

    private void loadUsers() {

        users.clear();

        List<String> lines = FileManager.loadLines(FILE);

        for (String line : lines) {

            if (line.isBlank())
                continue;

            String[] data = line.split("\\|");

            if (data.length != 5)
                continue;

            User user = new User(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    data[3],
                    Role.valueOf(data[4]));

            users.add(user);
        }
    }

    public void saveUsers() {

        ArrayList<String> lines = new ArrayList<>();

        for (User user : users) {

            lines.add(
                    user.getUserId() + "|" +
                            user.getName() + "|" +
                            user.getEmail() + "|" +
                            user.getPassword() + "|" +
                            user.getRole());

        }

        FileManager.saveLines(FILE, lines);
    }

    public void addUser(User user) {

        users.add(user);

        saveUsers();

    }

    public User findByEmail(String email) {

        for (User user : users) {

            if (user.getEmail().equalsIgnoreCase(email))

                return user;

        }

        return null;

    }

    public User findById(int id) {

        for (User user : users) {

            if (user.getUserId() == id)

                return user;

        }

        return null;

    }

    public boolean emailExists(String email) {

        return findByEmail(email) != null;

    }

    public ArrayList<User> getAllUsers() {

        return users;

    }

}