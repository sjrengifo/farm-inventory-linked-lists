package model;

import structures.*;
import java.util.*;

public class Cofre {
    private String tipo;
    private SimpleLinkedListAlmacenamientoCofre listaCofre;

    public Cofre(String tipo) {
        this.tipo = tipo;
        this.listaCofre = new SimpleLinkedListAlmacenamientoCofre();
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public SimpleLinkedListAlmacenamientoCofre getListaCofre() {
        return listaCofre;
    }

    public void setListaCofre(SimpleLinkedListAlmacenamientoCofre listaCofre) {
        this.listaCofre = listaCofre;
    }

    public void agregarCultivo(Cultivo cultivo) {
        listaCofre.add(cultivo);
    }

    public void mostrarCultivosInventario() {
        listaCofre.mostrarCultivos();
    }

    public void reconstruirCultivosDesdeNodos(List<NodeAlmacenamientoCofre> nodosOrdenados) {
        listaCofre.reconstruirDesdeNodos(nodosOrdenados);
    }

    public void ordenarCultivosPorNombre() {
        List<Cultivo> cultivos = listaCofre.toArrayList();
        Collections.sort(cultivos, Comparadores.porNombre);
        listaCofre.reconstruirDesdeArrayList(cultivos);
    }


    public int buscarCultivoPorNombre(String nombreCultivo) {
        List<Cultivo> cultivos = listaCofre.toArrayList(); // Convertir la lista enlazada a ArrayList (ya debería estar ordenada)

        // Asegurarse de que la lista esté ordenada antes de la búsqueda binaria
        Collections.sort(cultivos, Comparadores.porNombre);

        int start = 0;
        int end = cultivos.size() - 1;
        int found = -1;

        while (start <= end) {
            int mid = (start + end) / 2;
            String nombreActual = cultivos.get(mid).getNombre();

            // Comparar nombres ignorando mayúsculas y minúsculas
            if (nombreActual.equalsIgnoreCase(nombreCultivo)) {
                found = mid; // Cultivo encontrado
                break;
            } else if (nombreActual.compareToIgnoreCase(nombreCultivo) > 0) {
                end = mid - 1; // Buscar en el subarreglo inferior
            } else {
                start = mid + 1; // Buscar en el subarreglo superior
            }
        }

        return found;
    }

    @Override
    public String toString() {
        return "Cofre{" +
                "tipo='" + tipo + '\'' +
                ", listaCofre=" + listaCofre +
                '}';
    }
}
