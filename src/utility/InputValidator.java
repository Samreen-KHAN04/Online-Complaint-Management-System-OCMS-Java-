package utility;

public class InputValidator {

    public static boolean isValidEmail(String email) {

        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public static boolean isValidPassword(String password) {

        return password.length() >= 6;
    }

    public static boolean isEmpty(String text) {

        return text == null || text.trim().isEmpty();
    }

    public static boolean isValidTitle(String title) {

        return !isEmpty(title) && title.length() >= 3;
    }

    public static boolean isValidDescription(String description) {

        return !isEmpty(description) && description.length() >= 10;
    }
}