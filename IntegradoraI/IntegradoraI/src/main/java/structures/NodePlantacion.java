package structures;

import model.Cultivo;

import java.time.LocalDate;

public class NodePlantacion {

    private Cultivo cultivo;
    private LocalDate fechaPlantacion;

    private NodePlantacion next;

    public NodePlantacion(Cultivo cultivo) {

        this.cultivo = cultivo;
        this.fechaPlantacion = null;
    }

    public Cultivo getCultivo() {
        return cultivo;
    }

    public void setCultivo(Cultivo cultivo) {
        this.cultivo = cultivo;
    }

    public LocalDate getFechaPlantacion() {
        return fechaPlantacion;
    }

    public void setFechaPlantacion(LocalDate fechaPlantacion) {
        this.fechaPlantacion = fechaPlantacion;
    }

    public NodePlantacion getNext() {
        return next;
    }

    public void setNext(NodePlantacion next) {
        this.next = next;
    }
}