import java.time.LocalDate;
import java.util.Scanner;

import model.SecretMetadata;
import model.User;
import service.AccessControlService;
import service.AuditService;
import service.SecretsService;
import service.UserService;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static UserService userService = new UserService();
    static AccessControlService accessService = new AccessControlService();
    static SecretsService secretsService = new SecretsService();
    static AuditService auditService = new AuditService();

    public static void main(String[] args) {
        userService.addUser(new User(1, "System Admin", "admin@example.com", "ADMIN"));

        System.out.println("\n========================================");
        System.out.println(" ACCESS CONTROL & SECRETS GOVERNANCE");
        System.out.println("========================================");
        login();
    }

    public static void login() {
        while (true) {
            System.out.println("\nEnter User ID to Login (0 to Exit):");
            int id = readInt();

            if (id == 0) {
                System.out.println("Application closed.");
                return;
            }

            User currentUser = userService.searchUser(id);
            if (currentUser == null) {
                System.out.println("Invalid User ID!");
                continue;
            }

            System.out.println("\nWelcome, " + currentUser.getName());
            System.out.println("Role: " + currentUser.getRole());
            mainMenu(currentUser);
        }
    }

    public static void mainMenu(User currentUser) {
        boolean running = true;

        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. User Management");
            System.out.println("2. View Role Permissions");
            System.out.println("3. Submit Access Request");
            System.out.println("4. Manage Access Requests");
            System.out.println("5. View Secrets Inventory");
            System.out.println("6. Add Secret Metadata");
            System.out.println("7. Secret Expiry Monitoring");
            System.out.println("8. Deactivate Secret Record");
            System.out.println("9. View Audit Logs");
            System.out.println("10. Logout");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    if (accessService.hasPermission(currentUser, "VIEW_USERS")) {
                        userMenu(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 2:
                    accessService.displayRolePermissions();
                    break;
                case 3:
                    if (accessService.hasPermission(currentUser, "REQUEST_ACCESS")) {
                        submitAccessRequest(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 4:
                    if (accessService.hasPermission(currentUser, "VIEW_REQUESTS")) {
                        requestMenu(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 5:
                    if (accessService.hasPermission(currentUser, "VIEW_SECRETS")) {
                        secretsService.displaySecrets();
                        auditService.addLog("Viewed secrets inventory", currentUser.getName());
                    } else {
                        denied();
                    }
                    break;
                case 6:
                    if (accessService.hasPermission(currentUser, "MANAGE_SECRETS")) {
                        addSecret(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 7:
                    if (accessService.hasPermission(currentUser, "MANAGE_SECRETS")) {
                        secretsService.checkExpiry();
                        auditService.addLog("Checked secret expiry", currentUser.getName());
                    } else {
                        denied();
                    }
                    break;
                case 8:
                    if (accessService.hasPermission(currentUser, "MANAGE_SECRETS")) {
                        deactivateSecret(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 9:
                    if (accessService.hasPermission(currentUser, "VIEW_AUDIT_LOGS")) {
                        auditService.displayLogs();
                    } else {
                        denied();
                    }
                    break;
                case 10:
                    System.out.println("Logged out successfully.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void userMenu(User currentUser) {
        boolean running = true;

        while (running) {
            System.out.println("\n------- USER MANAGEMENT -------");
            System.out.println("1. Add User");
            System.out.println("2. Display All Users");
            System.out.println("3. Search User");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Back");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    if (accessService.hasPermission(currentUser, "ADD_USERS")) {
                        addUser(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 2:
                    userService.displayAllUsers();
                    break;
                case 3:
                    System.out.print("Enter User ID: ");
                    int searchId = readInt();
                    User found = userService.searchUser(searchId);
                    if (found != null) {
                        found.displayUser();
                    } else {
                        System.out.println("User not found!");
                    }
                    break;
                case 4:
                    if (accessService.hasPermission(currentUser, "ADD_USERS")) {
                        updateUser(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 5:
                    if (accessService.hasPermission(currentUser, "ADD_USERS")) {
                        deleteUser(currentUser);
                    } else {
                        denied();
                    }
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void addUser(User currentUser) {
        System.out.print("Enter User ID: ");
        int id = readInt();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Role (ADMIN/MANAGER/EMPLOYEE): ");
        String role = sc.nextLine().trim().toUpperCase();

        if (!role.equals("ADMIN") && !role.equals("MANAGER") && !role.equals("EMPLOYEE")) {
            System.out.println("Invalid role!");
            return;
        }

        userService.addUser(new User(id, name, email, role));
        auditService.addLog("Added user with ID " + id, currentUser.getName());
    }

    public static void updateUser(User currentUser) {
        System.out.print("Enter User ID to update: ");
        int id = readInt();
        if (userService.searchUser(id) == null) {
            System.out.println("User not found!");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.nextLine();
        System.out.print("Enter new email: ");
        String email = sc.nextLine();
        userService.updateUser(id, name, email);
        auditService.addLog("Updated user with ID " + id, currentUser.getName());
    }

    public static void deleteUser(User currentUser) {
        System.out.print("Enter User ID to delete: ");
        int id = readInt();
        if (id == currentUser.getUserId()) {
            System.out.println("You cannot delete your own account.");
            return;
        }
        if (userService.searchUser(id) == null) {
            System.out.println("User not found!");
            return;
        }

        userService.deleteUser(id);
        auditService.addLog("Deleted user with ID " + id, currentUser.getName());
    }

    public static void submitAccessRequest(User currentUser) {
        System.out.print("Enter resource name: ");
        String resource = sc.nextLine();
        System.out.print("Enter reason for access: ");
        String reason = sc.nextLine();
        accessService.submitRequest(currentUser.getName(), resource, reason);
        auditService.addLog("Submitted access request", currentUser.getName());
    }

    public static void requestMenu(User currentUser) {
        accessService.displayRequests();
        System.out.println("\n1. Approve Request");
        System.out.println("2. Reject Request");
        System.out.println("3. Back");
        System.out.print("Enter choice: ");
        int choice = readInt();

        if (choice == 3) {
            return;
        }

        if (choice == 1 || choice == 2) {
            if (!accessService.hasPermission(currentUser, "APPROVE_REQUESTS")) {
                denied();
                return;
            }
            System.out.print("Enter Request ID: ");
            int id = readInt();
            String status = choice == 1 ? "APPROVED" : "REJECTED";
            accessService.updateRequestStatus(id, status);
            auditService.addLog(status + " access request " + id, currentUser.getName());
        } else {
            System.out.println("Invalid choice!");
        }
    }

    public static void addSecret(User currentUser) {
        System.out.print("Enter Secret ID: ");
        int id = readInt();
        System.out.print("Enter Secret Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Owner: ");
        String owner = sc.nextLine();
        System.out.print("Enter Secret Type: ");
        String type = sc.nextLine();
        System.out.print("Enter Expiry Date (YYYY-MM-DD): ");
        String expiry = sc.nextLine();

        try {
            LocalDate.parse(expiry);
        } catch (Exception e) {
            System.out.println("Invalid date format!");
            return;
        }

        secretsService.addSecret(new SecretMetadata(id, name, owner, type, expiry, true));
        auditService.addLog("Added secret metadata: " + name, currentUser.getName());
    }

    public static void deactivateSecret(User currentUser) {
        System.out.print("Enter Secret ID: ");
        int id = readInt();
        secretsService.deactivateSecret(id);
        auditService.addLog("Deactivated secret record " + id, currentUser.getName());
    }

    public static void denied() {
        System.out.println("ACCESS DENIED! You do not have permission.");
    }

    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
