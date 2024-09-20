package structures;

import model.Cofre;

public class NodeCofre {

    private Cofre cofre;
    private int size;

    private NodeCofre next;

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public NodeCofre(Cofre cofre) {
        this.cofre = cofre;
        this.size = 0;
    }

    public Cofre getCofre() {
        return cofre;
    }

    public void setCofre(Cofre cofre) {
        this.cofre = cofre;
    }

    public NodeCofre getNext() {
        return next;
    }

    public void setNext(NodeCofre next) {
        this.next = next;
    }
}