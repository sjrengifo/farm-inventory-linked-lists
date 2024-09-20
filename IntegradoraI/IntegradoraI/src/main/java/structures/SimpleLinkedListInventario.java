package structures;

import model.Cultivo;

public class SimpleLinkedListInventario {
    private NodeCultivo first;

    public void add(Cultivo cultivo){
        if(first == null){
            first = new NodeCultivo(cultivo);
        }

        else {
            NodeCultivo tempNode = first;
            NodeCultivo newNode = new NodeCultivo(cultivo);
            newNode.setNext(tempNode);
            first = newNode;
        }
    }

    public void mostrarCultivos() {
        if (first == null) {
            System.out.println("La lista está vacía");
            return;
        }

        NodeCultivo actual = first; // Comenzar desde la cabeza de la lista
        while (actual != null) { // Mientras el nodo actual no sea null
            System.out.println(actual.getCultivo()); // Imprimir el dato del nodo actual
            actual = actual.getNext(); // Moverse al siguiente nodo
        }
    }

    public Cultivo encontrarCultivo(String nombre) {
        NodeCultivo actual = first;
        while (actual != null) {
            if (actual.getCultivo().getNombre().equalsIgnoreCase(nombre)) {
                return actual.getCultivo(); // Retorna el cultivo si se encuentra
            }
            actual = actual.getNext(); // Mueve al siguiente nodo
        }
        return null;
    }

    public void eliminarNodo(String nombre) {
        if (first == null) {
            return;
        }

        if (first.getCultivo().getNombre().equalsIgnoreCase(nombre)) {
            first = first.getNext();
            return;
        }

        NodeCultivo actual = first;
        NodeCultivo previo = null;

        while (actual != null && !actual.getCultivo().getNombre().equalsIgnoreCase(nombre)) {
            previo = actual;
            actual = actual.getNext();
        }

        if (actual == null) {
            return;
        }

        previo.setNext(actual.getNext());
    }

}
