package org.bank.system.security;

public enum Permission {

    SHOW_CLIENT_LIST(1, "Show Client List"),
    ADD_NEW_CLIENT(2, "Add New Client"),
    DELETE_CLIENT(4, "Delete Client"),
    UPDATE_CLIENT(8, "Update Client"),
    FIND_CLIENT(16, "Find Client"),
    TRANSACTIONS(32, "Transactions"),
    MANAGE_USERS(64, "Manage Users"),
    LOGIN_REGISTER(128, "Login Register");

    private final int value;
    private final String displayName;

    Permission(int value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }

    public static int getAllPermissions() {
        return -1;
    }

    public static int getSumOfAllPermissions() {
        int total = 0;

        for (Permission permission : Permission.values()) {
            total |= permission.getValue(); // total += permission.getValue();
        }

        return total; // 127
    }

    public int getValue() {
        return value;
    }

    public String getDisplayName() {
        return displayName;
    }
}
