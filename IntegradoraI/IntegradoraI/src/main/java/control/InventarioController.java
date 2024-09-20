package control;

import model.*;

import java.time.LocalDate;

public class InventarioController {

    private String estacionActual;
    private LocalDate fechaActual;

    public InventarioController() {
        this.fechaActual = LocalDate.now();
        this.estacionActual = determianarEstacion();
    }

    public LocalDate getFechaActual() {
        return fechaActual;
    }

    public void setFechaActual(LocalDate fechaActual) {
        this.fechaActual = fechaActual;
    }

    public String getEstacionActual() {
        estacionActual = determianarEstacion();
        return estacionActual;
    }

    public void setEstacionActual(String estacionActual) {
        this.estacionActual = estacionActual;
    }

    private String determianarEstacion() {
        int mesActualValor = fechaActual.getMonthValue();

        if (mesActualValor == 1 || mesActualValor == 2 || mesActualValor == 12) {
            estacionActual = "Invierno";
        } else if (mesActualValor >= 3 && mesActualValor <= 5) {
            estacionActual = "Primavera";
        } else if (mesActualValor >= 6 && mesActualValor <= 8) {
            estacionActual = "Verano";
        } else {
            estacionActual = "Otono";
        }
        return estacionActual;
    }

    public void avanzarTiempo(int dias) {
        fechaActual = fechaActual.plusDays(dias);
        System.out.println("El tiempo avanzado fue de: " + dias + " días.");
    }

    public Cultivo crearCultivoPorSeleccion(String seleccion) {
        switch (seleccion) {
            case "1.1":
                return new Cultivo(Primavera.AJO.getNombre(), "Primavera");
            case "1.2":
                return new Cultivo(Primavera.ALLIUM_AZUL.getNombre(), "Primavera");
            case "1.3":
                return new Cultivo(Primavera.ARROZ_SIN_MOLER.getNombre(), "Primavera");
            case "1.4":
                return new Cultivo(Primavera.CHIRIVIA.getNombre(), "Primavera");
            case "2.1":
                return new Cultivo(Verano.AMAPOLA.getNombre(), "Verano");
            case "2.2":
                return new Cultivo(Verano.ARANDANO.getNombre(), "Verano");
            case "2.3":
                return new Cultivo(Verano.CARAMBOLA.getNombre(), "Verano");
            case "2.4":
                return new Cultivo(Verano.CHILE.getNombre(), "Verano");
            case "3.1":
                return new Cultivo(Otono.ALCACHOFA.getNombre(), "Otono");
            case "3.2":
                return new Cultivo(Otono.AMARANTO.getNombre(), "Otono");
            case "3.3":
                return new Cultivo(Otono.BAYA_DE_GEMA_DULCE.getNombre(), "Otono");
            case "3.4":
                return new Cultivo(Otono.BERENJENA.getNombre(), "Otono");
            case "4.1":
                return new Cultivo(Invierno.MELON_DE_POLVO.getNombre(), "Invierno");
            case "5.1":
                return new Cultivo(OtrosCultivos.FIBRA_VEGETAL.getNombre(), "Multi-estacional");
            case "5.2":
                return new Cultivo(OtrosCultivos.FRUTA_MILENARIA.getNombre(), "Multi-estacional");
            case "5.3":
                return new Cultivo(OtrosCultivos.FRUTO_QI.getNombre(), "Multi-estacional");
            default:
                return null;
        }
    }

    public void addCultivoAlInventario(Cultivo cultivo) {
    }

    public void mostrarCultivosInventario() {
    }

    public String getTipoCofrePorSeleccion(int seleccion) {
        switch (seleccion) {
            case 1:
                return "Primavera";
            case 2:
                return "Verano";
            case 3:
                return "Otono";
            case 4:
                return "Invierno";
            case 5:
                return "Multi-estacional";
            case 6:
                return "Todos los tipos";
            default:
                return null;
        }
    }
}
