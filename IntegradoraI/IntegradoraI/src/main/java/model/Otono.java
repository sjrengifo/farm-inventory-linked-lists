package model;

public enum Otono {
    ALCACHOFA("Alcachofa"),
    AMARANTO("Amaranto"),
    BAYA_DE_GEMA_DULCE("Baya de gema dulce"),
    BERENJENA("Berenjena");

    private final String nombre;

    Otono(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
