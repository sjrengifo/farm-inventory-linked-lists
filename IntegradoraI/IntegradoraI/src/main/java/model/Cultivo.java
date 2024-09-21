package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Cultivo implements Serializable {
    private String nombre;
    private String tipo;
    private int diasCrecimiento;
    private String estado;

    public Cultivo(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.diasCrecimiento = 0;
        this.estado = "Vivo";
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDiasCrecimiento() {
        return diasCrecimiento;
    }

    public void setDiasCrecimiento(int diasCrecimiento) {
        this.diasCrecimiento = diasCrecimiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "(" + nombre + ", " + tipo + ", " + diasCrecimiento + ", " + estado + ")";
    }
}
