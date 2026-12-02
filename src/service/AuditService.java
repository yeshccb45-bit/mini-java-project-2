package service;

import java.util.ArrayList;
import model.AuditLog;

public class AuditService {
    private ArrayList<AuditLog> logs = new ArrayList<AuditLog>();

    public void addLog(String action, String performedBy) {
        logs.add(new AuditLog(action, performedBy));
    }

    public void displayLogs() {
        if (logs.isEmpty()) {
            System.out.println("No audit records available.");
            return;
        }
        System.out.println("\n--- AUDIT LOGS ---");
        for (AuditLog log : logs) {
            log.displayLog();
        }
    }
}
