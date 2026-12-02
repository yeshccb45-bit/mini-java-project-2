package model;

public class AccessRequest {
    private int requestId;
    private String userName;
    private String resourceName;
    private String reason;
    private String status;

    public AccessRequest(int requestId, String userName, String resourceName, String reason) {
        this.requestId = requestId;
        this.userName = userName;
        this.resourceName = resourceName;
        this.reason = reason;
        this.status = "PENDING";
    }

    public int getRequestId() { return requestId; }
    public String getUserName() { return userName; }
    public String getResourceName() { return resourceName; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void displayRequest() {
        System.out.println("Request ID    : " + requestId);
        System.out.println("User Name     : " + userName);
        System.out.println("Resource Name : " + resourceName);
        System.out.println("Reason        : " + reason);
        System.out.println("Status        : " + status);
        System.out.println("--------------------------------");
    }
}
