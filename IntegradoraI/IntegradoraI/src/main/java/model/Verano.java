package model;

public enum Verano {
    AMAPOLA("Amapola"),
    ARANDANO("Arándano"),
    CARAMBOLA("Carambola"),
    CHILE("Chile");

    private final String nombre;

    Verano(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
