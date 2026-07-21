package main;

import utility.ConsoleUI;
import model.*;
import repository.ComplaintRepository;
import repository.UserRepository;
import service.ComplaintService;
import service.UserService;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final UserRepository userRepository = new UserRepository();

    private static final ComplaintRepository complaintRepository = new ComplaintRepository();

    private static final UserService userService = new UserService(userRepository);

    private static final ComplaintService complaintService = new ComplaintService(complaintRepository);

    public static void main(String[] args) {

        while (true) {

            printMainMenu();

            System.out.print("Enter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Choice.");
                continue;

            }

            switch (choice) {

                case 1:

                    register();

                    break;

                case 2:

                    login();

                    break;

                case 3:

                    System.out.println("\nThank you for using the system.");

                    System.exit(0);

                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

    /**
     * Main Menu
     */
    private static void printMainMenu() {

        System.out.println();
        System.out.println("==================================================");
        System.out.println("     ONLINE COMPLAINT MANAGEMENT SYSTEM");
        System.out.println("==================================================");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("==================================================");

    }

    /**
     * Register User
     */
    private static void register() {

        System.out.println();
        System.out.println("--------------- REGISTER ---------------");

        System.out.print("Enter Name : ");
        String name = scanner.nextLine();

        System.out.print("Enter Email : ");
        String email = scanner.nextLine();

        System.out.print("Enter Password : ");
        String password = scanner.nextLine();

        boolean success = userService.registerUser(
                name,
                email,
                password);

        if (success) {

            System.out.println("\nRegistration Successful.");

        } else {

            System.out.println("\nRegistration Failed.");

        }

    }

    /**
     * Login
     */
    private static void login() {

        System.out.println();
        System.out.println("--------------- LOGIN ---------------");

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        User user = userService.login(email, password);

        if (user == null) {

            System.out.println("\nInvalid Email or Password.");

            return;

        }

        System.out.println("\nWelcome " + user.getName());

        if (user.getRole() == Role.ADMIN) {

            adminMenu(user);

        } else {

            userMenu(user);

        }

    }

    /**
     * User Menu
     */
    private static void userMenu(User user) {

        while (true) {

            System.out.println();
            System.out.println("==============================================");
            System.out.println("              USER DASHBOARD");
            System.out.println("==============================================");
            System.out.println("1. Submit Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Search Complaint");
            System.out.println("4. Close Complaint");
            System.out.println("5. View My Profile");
            System.out.println("6. Logout");
            System.out.println("==============================================");

            System.out.print("Enter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Choice.");
                continue;

            }

            switch (choice) {

                case 1:

                    submitComplaint(user);

                    break;

                case 2:

                    complaintService.viewMyComplaints(
                            user.getUserId());

                    break;

                case 3:

                    System.out.print("Enter Complaint ID : ");

                    String complaintId = scanner.nextLine();

                    complaintService.searchComplaint(
                            complaintId);

                    break;

                case 4:

                    System.out.print("Enter Complaint ID : ");

                    String closeId = scanner.nextLine();

                    complaintService.closeComplaint(
                            closeId);

                    break;

                case 5:

                    userService.displayProfile(user);

                    break;

                case 6:

                    System.out.println("\nLogged Out Successfully.");

                    return;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

    /**
     * Submit Complaint
     */
    private static void submitComplaint(User user) {

        System.out.println();
        System.out.println("========== SUBMIT COMPLAINT ==========");

        System.out.print("Complaint Title : ");

        String title = scanner.nextLine();

        System.out.print("Complaint Description : ");

        String description = scanner.nextLine();

        ComplaintCategory category = chooseCategory();

        ComplaintPriority priority = choosePriority();

        boolean success = complaintService.submitComplaint(

                user.getUserId(),

                title,

                description,

                category,

                priority

        );

        if (success) {

            System.out.println("\nComplaint Registered Successfully.");

        } else {

            System.out.println("\nFailed to Register Complaint.");

        }

    }

    /**
     * Admin Dashboard
     */
    private static void adminMenu(User admin) {

        while (true) {

            System.out.println();
            System.out.println("==============================================");
            System.out.println("             ADMIN DASHBOARD");
            System.out.println("==============================================");
            System.out.println("1. View All Complaints");
            System.out.println("2. Search Complaint");
            System.out.println("3. Assign Complaint");
            System.out.println("4. Update Complaint Status");
            System.out.println("5. Add Resolution");
            System.out.println("6. View Registered Users");
            System.out.println("7. Complaint Statistics");
            System.out.println("8. Logout");
            System.out.println("==============================================");

            System.out.print("Enter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Invalid Choice.");
                continue;

            }

            switch (choice) {

                case 1:

                    complaintService.viewAllComplaints();

                    break;

                case 2:

                    System.out.print("Enter Complaint ID : ");

                    String searchId = scanner.nextLine();

                    complaintService.searchComplaint(searchId);

                    break;

                case 3:

                    assignComplaint(admin);

                    break;

                case 4:

                    updateComplaintStatus();

                    break;

                case 5:

                    addResolution();

                    break;

                case 6:

                    userService.displayUsers();

                    break;

                case 7:

                    complaintService.showStatistics();

                    break;

                case 8:

                    System.out.println("\nLogged Out Successfully.");

                    return;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

    /**
     * Assign Complaint
     */
    private static void assignComplaint(User admin) {

        System.out.println();
        System.out.println("========== ASSIGN COMPLAINT ==========");

        System.out.print("Complaint ID : ");

        String complaintId = scanner.nextLine();

        boolean success = complaintService.assignComplaint(
                complaintId,
                admin.getName());

        if (success) {

            System.out.println("\nComplaint Assigned Successfully.");

        } else {

            System.out.println("\nAssignment Failed.");

        }

    }

    /**
     * Update Complaint Status
     */
    private static void updateComplaintStatus() {

        System.out.println();
        System.out.println("========== UPDATE STATUS ==========");

        System.out.print("Complaint ID : ");

        String complaintId = scanner.nextLine();

        ComplaintStatus status = chooseStatus();

        boolean success = complaintService.updateStatus(
                complaintId,
                status);

        if (success) {

            System.out.println("\nStatus Updated Successfully.");

        } else {

            System.out.println("\nStatus Update Failed.");

        }

    }

    /**
     * Add Resolution
     */
    private static void addResolution() {

        System.out.println();
        System.out.println("========== ADD RESOLUTION ==========");

        System.out.print("Complaint ID : ");

        String complaintId = scanner.nextLine();

        System.out.print("Resolution : ");

        String resolution = scanner.nextLine();

        boolean success = complaintService.addResolution(
                complaintId,
                resolution);

        if (success) {

            System.out.println("\nResolution Added Successfully.");

        } else {

            System.out.println("\nFailed To Add Resolution.");

        }

    }

    /**
     * Choose Complaint Category
     */
    private static ComplaintCategory chooseCategory() {

        while (true) {

            System.out.println("1. TECHNICAL");
            System.out.println("2. BILLING");
            System.out.println("3. SERVICE");
            System.out.println("4. PRODUCT");
            System.out.println("5. INFRASTRUCTURE");
            System.out.println("6. OTHER");

            System.out.print("Choice : ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        return ComplaintCategory.TECHNICAL;

                    case 2:
                        return ComplaintCategory.BILLING;

                    case 3:
                        return ComplaintCategory.SERVICE;

                    case 4:
                        return ComplaintCategory.PRODUCT;

                    case 5:
                        return ComplaintCategory.INFRASTRUCTURE;

                    case 6:
                        return ComplaintCategory.OTHER;

                    default:
                        System.out.println("Invalid Choice.");

                }

            } catch (Exception e) {

                System.out.println("Invalid Input.");

            }

        }

    }

    /**
     * Choose Complaint Priority
     */
    private static ComplaintPriority choosePriority() {

        while (true) {

            System.out.println();
            System.out.println("Select Priority");
            System.out.println("1. LOW");
            System.out.println("2. MEDIUM");
            System.out.println("3. HIGH");
            System.out.println("4. CRITICAL");
            System.out.print("Choice : ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        return ComplaintPriority.LOW;

                    case 2:
                        return ComplaintPriority.MEDIUM;

                    case 3:
                        return ComplaintPriority.HIGH;

                    case 4:
                        return ComplaintPriority.CRITICAL;

                    default:
                        System.out.println("Invalid Choice.");

                }

            } catch (Exception e) {

                System.out.println("Invalid Input.");

            }

        }

    }

    /**
     * Choose Complaint Status
     */
    private static ComplaintStatus chooseStatus() {

        while (true) {

            System.out.println("1. OPEN");
            System.out.println("2. ASSIGNED");
            System.out.println("3. IN_PROGRESS");
            System.out.println("4. RESOLVED");
            System.out.println("5. CLOSED");
            System.out.println("6. REJECTED");

            System.out.print("Choice : ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        return ComplaintStatus.OPEN;
                    case 2:
                        return ComplaintStatus.ASSIGNED;
                    case 3:
                        return ComplaintStatus.IN_PROGRESS;
                    case 4:
                        return ComplaintStatus.RESOLVED;
                    case 5:
                        return ComplaintStatus.CLOSED;
                    case 6:
                        return ComplaintStatus.REJECTED;

                    default:
                        System.out.println("Invalid Choice.");

                }

            } catch (Exception e) {

                System.out.println("Invalid Input.");

            }

        }

    }

    /**
     * Pause before returning to menu
     */
    private static void pressEnterToContinue() {

        System.out.println();
        System.out.print("Press Enter to continue...");
        scanner.nextLine();

    }

    /**
     * Print section title
     */
    private static void printHeading(String heading) {

        System.out.println();
        System.out.println("==============================================");
        System.out.println(" " + heading);
        System.out.println("==============================================");

    }

    /**
     * Display application banner
     */
    private static void showBanner() {

        System.out.println();
        System.out.println("************************************************");
        System.out.println("*                                              *");
        System.out.println("*      ONLINE COMPLAINT MANAGEMENT SYSTEM      *");
        System.out.println("*                                              *");
        System.out.println("*           Developed Using Core Java          *");
        System.out.println("*                                              *");
        System.out.println("************************************************");
        System.out.println();

    }

    /**
     * Clear console (works on most terminals by printing blank lines)
     */
    private static void clearScreen() {

        for (int i = 0; i < 30; i++) {

            System.out.println();

        }

    }

    /**
     * Read integer safely
     */
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            }

        }

    }

    /**
     * Read non-empty string safely
     */
    private static String readString(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {

                return input;

            }

            System.out.println("Input cannot be empty.");

        }

    }

    /**
     * Exit message
     */
    private static void exitApplication() {

        System.out.println();
        System.out.println("==============================================");
        System.out.println(" Thank you for using");
        System.out.println(" ONLINE COMPLAINT MANAGEMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("Have a nice day!");
        System.out.println();

        scanner.close();

        System.exit(0);

    }

}