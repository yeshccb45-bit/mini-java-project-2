package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditLog {
    private String action;
    private String performedBy;
    private String timestamp;

    public AuditLog(String action, String performedBy) {
        this.action = action;
        this.performedBy = performedBy;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    public String getAction() { return action; }
    public String getPerformedBy() { return performedBy; }
    public String getTimestamp() { return timestamp; }

    public void displayLog() {
        System.out.println("Action      : " + action);
        System.out.println("Performed By: " + performedBy);
        System.out.println("Timestamp   : " + timestamp);
        System.out.println("--------------------------------");
    }
}
