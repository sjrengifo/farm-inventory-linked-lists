package model;

public enum Invierno {
    MELON_DE_POLVO("Melón de polvo");

    private final String nombre;

    Invierno(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
