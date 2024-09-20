package model;

import model.*;
import structures.*;
import java.util.Comparator;

public class Comparadores {

    public static Comparator<Cultivo> porNombre = new Comparator<Cultivo>() {
        @Override
        public int compare(Cultivo c1, Cultivo c2) {
            return c1.getNombre().compareToIgnoreCase(c2.getNombre());
        }
    };

    public static Comparator<Cultivo> porTipo = new Comparator<Cultivo>() {
        @Override
        public int compare(Cultivo c1, Cultivo c2) {
            return c1.getTipo().compareToIgnoreCase(c2.getTipo());
        }
    };

    public static Comparator<Cultivo> porDiasCrecimiento = new Comparator<Cultivo>() {
        @Override
        public int compare(Cultivo c1, Cultivo c2) {
            return Integer.compare(c1.getDiasCrecimiento(), c2.getDiasCrecimiento());
        }
    };

    public static Comparator<NodeAlmacenamientoCofre> porCantidadAscendente = new Comparator<NodeAlmacenamientoCofre>() {
        @Override
        public int compare(NodeAlmacenamientoCofre n1, NodeAlmacenamientoCofre n2) {
            return Integer.compare(n1.getCantidadCultivo(), n2.getCantidadCultivo());
        }
    };

    public static Comparator<NodeAlmacenamientoCofre> porCantidadDescendente = new Comparator<NodeAlmacenamientoCofre>() {
        @Override
        public int compare(NodeAlmacenamientoCofre n1, NodeAlmacenamientoCofre n2) {
            return Integer.compare(n2.getCantidadCultivo(), n1.getCantidadCultivo());
        }
    };
}
