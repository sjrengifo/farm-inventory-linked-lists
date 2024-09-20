package structures;

import model.Cofre;

import java.util.ArrayList;
import java.util.List;

public class SimpleLinkedListCofre {
    private NodeCofre first;
    private int size;

    public void add(Cofre cofre){
        if(first == null){
            first = new NodeCofre(cofre);
            this.size++;
        }

        else {
            NodeCofre tempNode = first;
            NodeCofre newNode = new NodeCofre(cofre);
            newNode.setSize(this.size);
            newNode.setNext(tempNode);
            this.size++;
            // tempNode.setSize(newNode.getSize()+1);
            first = newNode;
        }

    }

    public NodeCofre getFirst() {
        return first;
    }

    public void setFirst(NodeCofre first) {
        this.first = first;
    }

    public void mostrarCultivos() {
        if (first == null) {
            System.out.println("La lista está vacía");
            return;
        }

        NodeCofre actual = first; // Comenzar desde la cabeza de la lista
        while (actual != null) { // Mientras el nodo actual no sea null
            System.out.println(actual.getCofre()); // Imprimir el dato del nodo actual
            actual = actual.getNext(); // Moverse al siguiente nodo
        }
    }

    public Cofre encontrarCofre(int size) {
        NodeCofre actual = first;
        while (actual != null) {
            if (actual.getSize() == size) {
                return actual.getCofre();
            }
            actual = actual.getNext();
        }
        return null;
    }

    /*
    public List<Cofre> toArrayList() {
        List<Cofre> list = new ArrayList<>();
        NodeCofre current = first;
        while (current != null) {
            list.add(current.getCofre());
            current = current.getNext();
        }
        return list;
    }
     */

    public List<Cofre> toArrayList() {
        List<Cofre> list = new ArrayList<>();
        NodeCofre current = first;
        while (current != null) {
            // Agrega cada elemento al inicio de la lista para invertir el orden
            list.add(0, current.getCofre());
            current = current.getNext();
        }
        return list;
    }


    // Método para reconstruir la lista enlazada desde un ArrayList
    public void reconstruirDesdeArrayList(List<Cofre> cofres) {
        this.first = null;
        this.size = 0;
        for (Cofre cofre : cofres) {
            add(cofre);
        }
    }

}
