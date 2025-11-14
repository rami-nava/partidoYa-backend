package com.partidoya.api.model;

public enum Position {
    CENTRO_DELANTERO("Centro delantero (9)"),
    MEDIO_CAMPISTA("Medio campista"),
    ENGANCHE("Enganche (10)"),
    DEFENSOR_CENTRAL("Defensor Central"),
    LATERAL_IZQUIERDO("Lateral izquierdo (3)"),
    LATERAL_DERECHO("Lateral derecho (4)");

    private final String displayName;

    Position(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
