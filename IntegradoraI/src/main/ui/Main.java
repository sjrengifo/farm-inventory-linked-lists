package ui;

import model.*;
import exceptions.*;

import java.util.Scanner;

public class Main {
    private static InventarioController inventarioController = new InventarioController();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    crearCultivo();
                    break;
                case 2:
                    crearCofre();
                    break;
                case 3:
                    moverCultivoACofre();
                    break;
                case 4:
                    retirarCultivoDeCofre();
                    break;
                case 5:
                    ordenarCultivosEnCofre();
                    break;
                case 6:
                    buscarCultivoEnCofre();
                    break;
                case 7:
                    listarCultivosEnCofre();
                    break;
                case 8:
                    listarCultivosPlantados();
                    break;
                case 9:
                    listarCultivosEnInventario();
                    break;
                case 10:
                    plantarCultivo();
                    break;
                case 11:
                    cosecharCultivo();
                    break;
                case 12:
                    guardarCofres();
                    break;
                case 13:
                    avanzarTiempo();
                    break;
                case 14:
                    System.out.println("Saliendo del programa.");
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("Fecha actual: ";
        System.out.println("Estación actual: ";
        System.out.println("---- | CREAR OBJETOS | ----");
        System.out.println("1. Crear cultivo en inventario");
        System.out.println("2. Crear un nuevo cofre");
        System.out.println("3. Mover cultivo al cofre");
        System.out.println("---- | GESTIONAR COFRE | ----");
        System.out.println("4. Retirar cultivo de un cofre");
        System.out.println("5. Ordenar cultivos en un cofre");
        System.out.println("6. Buscar cultivo en un cofre");
        System.out.println("---- | IMPRIMIR LISTAS | ----");
        System.out.println("7. Listar cultivos en un cofre");
        System.out.println("8. Listar cultivos plantados");
        System.out.println("9. Listar cultivos en inventario");
        System.out.println("---- | GESTION PLANTACION | ----");
        System.out.println("10. Plantar cultivo");
        System.out.println("11. Cosechar cultivo");
        System.out.println("---- | EXTRAS | ----");
        System.out.println("12. Guardar cofres");
        System.out.println("13. Avanzar tiempo");
        System.out.println("14. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void crearCultivo() {
    }

    private static void crearCofre() {
    }

    private static void moverCultivoACofre() {
    }


    private static void avanzarTiempo() {
    }

    private static void ordenarCultivosEnCofre() {
    }

    private static void buscarCultivoEnCofre() {
    }

    private static void listarCultivosEnCofre() {
    }

    private static void guardarCofres() {
    }

    private static void listarCultivosEnInventario() {
    }

    private static void plantarCultivo() {
    }

    private static void cosecharCultivo() {
        System.out.print("Ingrese el nombre del cultivo a cosechar: ");
    }

    private static void listarCultivosPlantados() {
    }

    private static void retirarCultivoDeCofre() {
        System.out.print("Ingrese el índice del cofre del que desea retirar el cultivo: ");
        System.out.print("Ingrese el nombre del cultivo a retirar: ");

}
