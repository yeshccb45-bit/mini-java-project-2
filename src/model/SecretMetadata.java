package model;

public class SecretMetadata {
    private int secretId;
    private String secretName;
    private String owner;
    private String secretType;
    private String expiryDate;
    private boolean active;

    public SecretMetadata(int secretId, String secretName, String owner,
                          String secretType, String expiryDate, boolean active) {
        this.secretId = secretId;
        this.secretName = secretName;
        this.owner = owner;
        this.secretType = secretType;
        this.expiryDate = expiryDate;
        this.active = active;
    }

    public int getSecretId() { return secretId; }
    public String getSecretName() { return secretName; }
    public String getOwner() { return owner; }
    public String getSecretType() { return secretType; }
    public String getExpiryDate() { return expiryDate; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void displaySecret() {
        System.out.println("Secret ID   : " + secretId);
        System.out.println("Secret Name : " + secretName);
        System.out.println("Owner       : " + owner);
        System.out.println("Type        : " + secretType);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("Status      : " + (active ? "Active" : "Inactive"));
        System.out.println("--------------------------------");
    }
}
