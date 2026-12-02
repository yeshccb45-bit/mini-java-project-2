package model;

public class Permission {
    private int permissionId;
    private String permissionName;
    private String description;

    public Permission(int permissionId, String permissionName, String description) {
        this.permissionId = permissionId;
        this.permissionName = permissionName;
        this.description = description;
    }

    public int getPermissionId() { return permissionId; }
    public String getPermissionName() { return permissionName; }
    public String getDescription() { return description; }

    public void displayPermission() {
        System.out.println("Permission ID   : " + permissionId);
        System.out.println("Permission Name : " + permissionName);
        System.out.println("Description     : " + description);
        System.out.println("------------------------------");
    }
}
