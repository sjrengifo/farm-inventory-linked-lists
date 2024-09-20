package structures;

import model.Cultivo;

public class NodeAlmacenamientoCofre {

    private Cultivo cultivo;
    private int cantidadCultivo;

    private NodeAlmacenamientoCofre next;

    public NodeAlmacenamientoCofre(Cultivo cultivo) {
        this.cultivo = cultivo;
        this.cantidadCultivo = 1;
    }

    public Cultivo getCultivo() {
        return cultivo;
    }

    public void setCultivo(Cultivo cultivo) {
        this.cultivo = cultivo;
    }

    public NodeAlmacenamientoCofre getNext() {
        return next;
    }

    public void setNext(NodeAlmacenamientoCofre next) {
        this.next = next;
    }

    public int getCantidadCultivo() {
        return cantidadCultivo;
    }

    public void sumarCantidadCultivo() {
        this.cantidadCultivo = cantidadCultivo+1;
    }

    public void setCantidadCultivo(int cantidadCultivo) {
        this.cantidadCultivo = cantidadCultivo;
    }

}