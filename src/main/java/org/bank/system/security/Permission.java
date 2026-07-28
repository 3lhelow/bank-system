package org.bank.system.security;

public enum Permission {

    SHOW_CLIENT_LIST(1),
    ADD_NEW_CLIENT(2),
    DELETE_CLIENT(4),
    UPDATE_CLIENT(8),
    FIND_CLIENT(16),
    TRANSACTIONS(32),
    MANAGE_USERS(64);

    private final int value;

    Permission(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static int getAllPermissions() {
        int total = 0;

        for (Permission permission : Permission.values()) {
            total |= permission.getValue(); // total += permission.getValue();
        }

        return total;
    }

}
