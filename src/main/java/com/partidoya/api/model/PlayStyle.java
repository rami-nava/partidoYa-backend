package com.partidoya.api.model;

public enum PlayStyle {
    COMPETITIVO("Competitivo"),
    CASUAL("Casual");

    private final String displayName;

    PlayStyle(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
