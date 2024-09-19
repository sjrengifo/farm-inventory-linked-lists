package model;

public enum OtrosCultivos {

    FIBRA_VEGETAL("Fibra vegetal"),
    FRUTA_MILENARIA("Fruta milenaria"),
    FRUTO_QI("Fruto Qi");

    private final String nombre;

    OtrosCultivos(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
