package structures;

import model.Cultivo;

public class NodeCultivo {

    private Cultivo cultivo;

    private NodeCultivo next;

    public NodeCultivo(Cultivo cultivo) {
        this.cultivo = cultivo;
    }

    public Cultivo getCultivo() {
        return cultivo;
    }

    public void setCultivo(Cultivo cultivo) {
        this.cultivo = cultivo;
    }

    public NodeCultivo getNext() {
        return next;
    }

    public void setNext(NodeCultivo next) {
        this.next = next;
    }
}