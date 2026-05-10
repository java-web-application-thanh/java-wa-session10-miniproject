package com.re.minipj.model;

public enum ItemType {
    DEVICE("Thiết bị"),
    LAB("Phòng Lab");

    private final String displayName;

    ItemType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
