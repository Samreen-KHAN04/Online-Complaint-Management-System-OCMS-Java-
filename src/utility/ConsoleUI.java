package utility;

public class ConsoleUI {

    // ======================================================
    // ANSI COLORS
    // ======================================================

    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";

    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // ======================================================
    // CLEAR SCREEN
    // ======================================================

    public static void clear() {

        for (int i = 0; i < 35; i++) {

            System.out.println();

        }

    }

    // ======================================================
    // APPLICATION BANNER
    // ======================================================

    public static void banner() {

        System.out.println(CYAN + BOLD);

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                            ║");
        System.out.println("║             ONLINE COMPLAINT MANAGEMENT SYSTEM (OCMS)                      ║");
        System.out.println("║                                                                            ║");
        System.out.println("║                  Complaint | Track | Resolve                               ║");
        System.out.println("║                                                                            ║");
        System.out.println("║                         Version 1.0                                        ║");
        System.out.println("║                                                                            ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");

        System.out.println(RESET);

    }

    // ======================================================
    // HEADER
    // ======================================================

    public static void header(String title) {

        System.out.println(CYAN + BOLD);

        System.out.println("══════════════════════════════════════════════════════════════════════════════");
        System.out.printf("%42s%n", title);
        System.out.println("══════════════════════════════════════════════════════════════════════════════");

        System.out.println(RESET);

    }

    // ======================================================
    // DIVIDER
    // ======================================================

    public static void divider() {

        System.out.println("──────────────────────────────────────────────────────────────────────────────");

    }

    // ======================================================
    // MENU ITEM
    // ======================================================

    public static void menuItem(int number, String text) {

        System.out.printf(WHITE + "   [%d] %-30s%n%n" + RESET,
                number,
                text);

    }

    // ======================================================
    // INPUT PROMPT
    // ======================================================

    public static void input(String message) {

        System.out.print(PURPLE + message + RESET);

    }

    // ======================================================
    // SUB HEADER
    // ======================================================

    public static void subHeader(String title) {

        System.out.println(BLUE);

        System.out.println("----------------------------------------------");
        System.out.println(title);
        System.out.println("----------------------------------------------");

        System.out.println(RESET);

    }

    // ======================================================
    // LOADING
    // ======================================================

    public static void loading(String message) {

        System.out.print(CYAN + message);

        try {

            for (int i = 0; i < 5; i++) {

                Thread.sleep(250);

                System.out.print(".");

            }

        }

        catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

        System.out.println(RESET);

    }

    // ======================================================
    // SUCCESS MESSAGE
    // ======================================================

    public static void success(String message) {

        System.out.println();
        System.out.println(GREEN + "------------------------------------------------------------");
        System.out.println("[SUCCESS] " + message);
        System.out.println("------------------------------------------------------------" + RESET);
        System.out.println();

    }

    // ======================================================
    // ERROR MESSAGE
    // ======================================================

    public static void error(String message) {

        System.out.println();
        System.out.println(RED + "------------------------------------------------------------");
        System.out.println("[ERROR] " + message);
        System.out.println("------------------------------------------------------------" + RESET);
        System.out.println();

    }

    // ======================================================
    // WARNING MESSAGE
    // ======================================================

    public static void warning(String message) {

        System.out.println();
        System.out.println(YELLOW + "------------------------------------------------------------");
        System.out.println("[WARNING] " + message);
        System.out.println("------------------------------------------------------------" + RESET);
        System.out.println();

    }

    // ======================================================
    // INFORMATION MESSAGE
    // ======================================================

    public static void info(String message) {

        System.out.println();
        System.out.println(BLUE + "------------------------------------------------------------");
        System.out.println("[INFO] " + message);
        System.out.println("------------------------------------------------------------" + RESET);
        System.out.println();

    }

    // ======================================================
    // COMPLAINT TABLE
    // ======================================================

    public static void complaintTableHeader() {

        System.out.println(CYAN);

        System.out.println("+------------+------------------------------+-----------+--------------+");
        System.out.println("| ID         | Title                        | Priority  | Status       |");
        System.out.println("+------------+------------------------------+-----------+--------------+");

        System.out.println(RESET);

    }

    public static void complaintRow(String id,
            String title,
            String priority,
            String status) {

        System.out.printf("| %-10s | %-28s | %-9s | %-12s |%n",
                id,
                title,
                priority,
                status);

    }

    public static void complaintTableFooter() {

        System.out.println("+------------+------------------------------+-----------+--------------+");

    }

    // ======================================================
    // USER TABLE
    // ======================================================

    public static void userTableHeader() {

        System.out.println(CYAN);

        System.out.println("+--------+----------------------+------------------------------+----------+");
        System.out.println("| ID     | Name                 | Email                        | Role     |");
        System.out.println("+--------+----------------------+------------------------------+----------+");

        System.out.println(RESET);

    }

    public static void userRow(String id,
            String name,
            String email,
            String role) {

        System.out.printf("| %-6s | %-20s | %-28s | %-8s |%n",
                id,
                name,
                email,
                role);

    }

    public static void userTableFooter() {

        System.out.println("+--------+----------------------+------------------------------+----------+");

    }

    // ======================================================
    // USER PROFILE
    // ======================================================

    public static void profileCard(String id,
            String name,
            String email,
            String role) {

        System.out.println(CYAN);

        System.out.println("========================================================");
        System.out.println("                    USER PROFILE");
        System.out.println("========================================================");

        System.out.printf("User ID : %s%n", id);
        System.out.printf("Name    : %s%n", name);
        System.out.printf("Email   : %s%n", email);
        System.out.printf("Role    : %s%n", role);

        System.out.println("========================================================");

        System.out.println(RESET);

    }

    // ======================================================
    // STATISTICS CARD
    // ======================================================

    public static void statisticsCard(int total,
            int open,
            int assigned,
            int inProgress,
            int resolved,
            int closed) {

        System.out.println(CYAN);

        System.out.println("========================================================");
        System.out.println("               COMPLAINT STATISTICS");
        System.out.println("========================================================");

        System.out.printf("Total Complaints : %d%n", total);
        System.out.printf("Open             : %d%n", open);
        System.out.printf("Assigned         : %d%n", assigned);
        System.out.printf("In Progress      : %d%n", inProgress);
        System.out.printf("Resolved         : %d%n", resolved);
        System.out.printf("Closed           : %d%n", closed);

        System.out.println("========================================================");

        System.out.println(RESET);

    }

    // ======================================================
    // PAUSE
    // ======================================================

    public static void pause() {

        divider();

        System.out.print("Press ENTER to continue...");

        try {

            System.in.read();

        }

        catch (Exception ignored) {

        }

    }

}
