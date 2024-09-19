package model;

public enum Primavera {
    AJO("Ajo"),
    ALLIUM_AZUL("Allium azul"),
    ARROZ_SIN_MOLER("Arroz sin moler"),
    CHIRIVIA("Chirivía");

    private final String nombre;

    Primavera(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
