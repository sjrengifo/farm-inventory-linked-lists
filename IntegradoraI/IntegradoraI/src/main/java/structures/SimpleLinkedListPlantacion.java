package structures;

import model.Cultivo;

public class SimpleLinkedListPlantacion {
    private NodePlantacion first;

    public void add(Cultivo cultivo){
        if(first == null){
            first = new NodePlantacion(cultivo);
        }

        else {
            NodePlantacion tempNode = first;
            NodePlantacion newNode = new NodePlantacion(cultivo);
            newNode.setNext(tempNode);
            first = newNode;
        }
    }

    public void mostrarCultivos() {
        if (first == null) {
            System.out.println("La lista está vacía");
            return;
        }

        NodePlantacion actual = first; // Comenzar desde la cabeza de la lista
        while (actual != null) { // Mientras el nodo actual no sea null
            System.out.println(actual.getCultivo()); // Imprimir el dato del nodo actual
            actual = actual.getNext(); // Moverse al siguiente nodo
        }
    }

    public Cultivo encontrarCultivo(String nombre) {
        NodePlantacion actual = first;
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

        NodePlantacion actual = first;
        NodePlantacion previo = null;

        while (actual != null && !actual.getCultivo().getNombre().equalsIgnoreCase(nombre)) {
            previo = actual;
            actual = actual.getNext();
        }

        if (actual == null) {
            return;
        }

        previo.setNext(actual.getNext());
    }

    public NodePlantacion encontrarNodo(String nombre) {
        NodePlantacion actual = first;
        while (actual != null) {
            if (actual.getCultivo().getNombre().equalsIgnoreCase(nombre)) {
                return actual; // Retorna el cultivo si se encuentra
            }
            actual = actual.getNext(); // Mueve al siguiente nodo
        }
        return null;
    }

}
