package structures;

import model.Cultivo;

import java.util.ArrayList;
import java.util.List;

public class SimpleLinkedListAlmacenamientoCofre {
    private NodeAlmacenamientoCofre first;
    private int size;

    public void add(Cultivo cultivo){
        if(first == null){
            first = new NodeAlmacenamientoCofre(cultivo);
            this.size++;
        }

        else if (this.size < 50){
            //
            // Si al recorrer los nodos, uno de ellos tiene un cultivo con mismo nombre
            // Sumar Indice de NODO
            //
            NodeAlmacenamientoCofre cultivoMismoTipoEnCasilla = cultivoMismoTipoEnCasilla(cultivo.getNombre());
            if(cultivoMismoTipoEnCasilla != null) {
                cultivoMismoTipoEnCasilla.sumarCantidadCultivo();
            } else {
                NodeAlmacenamientoCofre tempNode = first;
                NodeAlmacenamientoCofre newNode = new NodeAlmacenamientoCofre(cultivo);
                newNode.setNext(tempNode);
                this.size++;
                first = newNode;
            }
        }

        else {
            System.out.println("El cofre puede almacenar maximo 50 cultivos");
        }
    }

    public NodeAlmacenamientoCofre cultivoMismoTipoEnCasilla(String nombreCultivo){
        NodeAlmacenamientoCofre actual = first;

        while (actual != null) {
            if (actual.getCantidadCultivo() < 25 && actual.getCultivo().getNombre().equalsIgnoreCase(nombreCultivo)) {
                return actual;
            }
            actual = actual.getNext();
        }
        return null;
    }

    public void mostrarCultivos() {
        if (first == null) {
            System.out.println("La lista está vacía");
            return;
        }

        NodeAlmacenamientoCofre actual = first; // Comenzar desde la cabeza de la lista
        while (actual != null) { // Mientras el nodo actual no sea null
            System.out.println(actual.getCultivo()); // Imprimir el dato del nodo actual
            actual = actual.getNext(); // Moverse al siguiente nodo
        }
    }

    // Método para convertir la lista enlazada a ArrayList
    public List<Cultivo> toArrayList() {
        List<Cultivo> list = new ArrayList<>();
        NodeAlmacenamientoCofre actual = first;
        while (actual != null) {
            list.add(actual.getCultivo());
            actual = actual.getNext();
        }
        return list;
    }

    // Método para convertir la lista enlazada a una lista de nodos
    public List<NodeAlmacenamientoCofre> toNodeList() {
        List<NodeAlmacenamientoCofre> nodeList = new ArrayList<>();
        NodeAlmacenamientoCofre actual = first;
        while (actual != null) {
            nodeList.add(actual);
            actual = actual.getNext();
        }
        return nodeList;
    }

    public void reconstruirDesdeArrayList(List<Cultivo> listaOrdenada) {
        // Reiniciar la lista enlazada
        this.first = null;
        this.size = 0;

        // Añadir cada cultivo de la lista ordenada a la lista enlazada
        for (Cultivo cultivo : listaOrdenada) {
            this.add(cultivo);
        }
    }

    public void reconstruirDesdeNodos(List<NodeAlmacenamientoCofre> nodosOrdenados) {
        this.first = null;
        this.size = 0;

        // Añadir cada nodo en la lista enlazada
        for (NodeAlmacenamientoCofre nodo : nodosOrdenados) {
            nodo.setNext(null); // Limpia la referencia 'next'
            if (this.first == null) {
                this.first = nodo;
            } else {
                NodeAlmacenamientoCofre temp = this.first;
                while (temp.getNext() != null) {
                    temp = temp.getNext();
                }
                temp.setNext(nodo);
            }
            this.size++;
        }
    }

    public void eliminarNodo(String nombreCultivo) {
        if (first == null) {
            return;
        }

        // Caso especial: el nodo a eliminar es el primero
        if (first.getCultivo().getNombre().equalsIgnoreCase(nombreCultivo)) {
            first = first.getNext();
            size--;
            return;
        }

        NodeAlmacenamientoCofre actual = first;
        NodeAlmacenamientoCofre previo = null;

        // Buscar el nodo a eliminar
        while (actual != null && !actual.getCultivo().getNombre().equalsIgnoreCase(nombreCultivo)) {
            previo = actual;
            actual = actual.getNext();
        }

        if (actual == null) {
            return; // No se encontró el nodo
        }

        // Eliminar el nodo de la lista
        previo.setNext(actual.getNext());
        size--;
    }

}
