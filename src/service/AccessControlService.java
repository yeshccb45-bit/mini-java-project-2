package service;

import java.util.ArrayList;
import model.AccessRequest;
import model.User;

public class AccessControlService {
    private ArrayList<AccessRequest> requests = new ArrayList<AccessRequest>();
    private int nextRequestId = 1;

    public boolean hasPermission(User user, String permission) {
        if (user == null) {
            return false;
        }

        String role = user.getRole().toUpperCase();
        if (role.equals("ADMIN")) {
            return true;
        }
        if (role.equals("MANAGER")) {
            return permission.equals("VIEW_USERS")
                    || permission.equals("VIEW_SECRETS")
                    || permission.equals("MANAGE_SECRETS")
                    || permission.equals("VIEW_AUDIT_LOGS")
                    || permission.equals("VIEW_REQUESTS")
                    || permission.equals("APPROVE_REQUESTS");
        }
        if (role.equals("EMPLOYEE")) {
            return permission.equals("VIEW_SECRETS")
                    || permission.equals("REQUEST_ACCESS");
        }
        return false;
    }

    public void displayRolePermissions() {
        System.out.println("\n--- ROLE PERMISSIONS ---");
        System.out.println("ADMIN:");
        System.out.println("All system operations");
        System.out.println("\nMANAGER:");
        System.out.println("View users, view/manage secret metadata,");
        System.out.println("view audit logs and manage access requests");
        System.out.println("\nEMPLOYEE:");
        System.out.println("View secret metadata and request access");
    }

    public void submitRequest(String userName, String resourceName, String reason) {
        AccessRequest request = new AccessRequest(
                nextRequestId++, userName, resourceName, reason);
        requests.add(request);
        System.out.println("Access request submitted successfully!");
        System.out.println("Request ID: " + request.getRequestId());
    }

    public void displayRequests() {
        if (requests.isEmpty()) {
            System.out.println("No access requests found.");
            return;
        }
        System.out.println("\n--- ACCESS REQUESTS ---");
        for (AccessRequest request : requests) {
            request.displayRequest();
        }
    }

    public void updateRequestStatus(int requestId, String status) {
        for (AccessRequest request : requests) {
            if (request.getRequestId() == requestId) {
                if (!request.getStatus().equals("PENDING")) {
                    System.out.println("This request has already been processed.");
                    return;
                }
                request.setStatus(status);
                System.out.println("Request " + status.toLowerCase() + " successfully!");
                return;
            }
        }
        System.out.println("Request not found!");
    }
}
