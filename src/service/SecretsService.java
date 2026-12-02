package service;

import java.time.LocalDate;
import java.util.ArrayList;
import model.SecretMetadata;

public class SecretsService {
    private ArrayList<SecretMetadata> secrets = new ArrayList<SecretMetadata>();

    public void addSecret(SecretMetadata secret) {
        for (SecretMetadata existing : secrets) {
            if (existing.getSecretId() == secret.getSecretId()) {
                System.out.println("Secret ID already exists!");
                return;
            }
        }
        secrets.add(secret);
        System.out.println("Secret metadata added successfully!");
    }

    public void displaySecrets() {
        if (secrets.isEmpty()) {
            System.out.println("No secret records available.");
            return;
        }
        System.out.println("\n--- SECRETS INVENTORY ---");
        for (SecretMetadata secret : secrets) {
            secret.displaySecret();
        }
    }

    public void checkExpiry() {
        if (secrets.isEmpty()) {
            System.out.println("No secret records available.");
            return;
        }

        LocalDate today = LocalDate.now();
        boolean found = false;
        System.out.println("\n--- SECRET EXPIRY REPORT ---");

        for (SecretMetadata secret : secrets) {
            if (!secret.isActive()) {
                continue;
            }

            LocalDate expiryDate = LocalDate.parse(secret.getExpiryDate());
            if (expiryDate.isBefore(today) || expiryDate.isEqual(today)) {
                System.out.println(secret.getSecretName() + " - EXPIRED / EXPIRES TODAY");
                found = true;
            } else if (!expiryDate.isAfter(today.plusDays(30))) {
                System.out.println(secret.getSecretName() + " - EXPIRING SOON");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expired or soon-to-expire records.");
        }
    }

    public void deactivateSecret(int secretId) {
        for (SecretMetadata secret : secrets) {
            if (secret.getSecretId() == secretId) {
                secret.setActive(false);
                System.out.println("Secret record deactivated!");
                return;
            }
        }
        System.out.println("Secret record not found!");
    }
}
