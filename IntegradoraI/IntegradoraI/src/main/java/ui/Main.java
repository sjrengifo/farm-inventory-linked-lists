package ui;

import model.*;
import control.*;
import exceptions.*;

import java.util.Scanner;

public class Main {
    private static InventarioController inventarioController = new InventarioController();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inventarioController.load();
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
        System.out.println("Fecha actual: " + inventarioController.getFechaActual());
        System.out.println("Estación actual: " + inventarioController.getEstacionActual());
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
        System.out.println("Seleccione un cultivo:");
        System.out.println("Cultivos de Primavera:");
        System.out.println("1.1 Ajo");
        System.out.println("1.2 Allium azul");
        System.out.println("1.3 Arroz sin moler");
        System.out.println("1.4 Chirivía");
        System.out.println("Cultivos de Verano:");
        System.out.println("2.1 Amapola");
        System.out.println("2.2 Arándano");
        System.out.println("2.3 Carambola");
        System.out.println("2.4 Chile");
        System.out.println("Cultivos de Otoño:");
        System.out.println("3.1 Alcachofa");
        System.out.println("3.2 Amaranto");
        System.out.println("3.3 Baya de gema dulce");
        System.out.println("3.4 Berenjena");
        System.out.println("Cultivos de Invierno:");
        System.out.println("4.1 Melón de polvo");
        System.out.println("Otros cultivos:");
        System.out.println("5.1 Fibra vegetal");
        System.out.println("5.2 Fruta milenaria");
        System.out.println("5.3 Fruto Qi");
        System.out.print("Seleccione el número del cultivo: ");
        String seleccion = scanner.nextLine();

        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
        if (cultivo != null) {
            inventarioController.addCultivoAlInventario(cultivo);
            System.out.println("Cultivo " + cultivo.getNombre() + " creado y agregado al inventario.");
        } else {
            System.out.println("Selección no válida.");
        }
    }

    private static void crearCofre() {
        System.out.println("Seleccione el tipo de cofre:");
        System.out.println("1. Cofre para cultivos de Primavera");
        System.out.println("2. Cofre para cultivos de Verano");
        System.out.println("3. Cofre para cultivos de Otoño");
        System.out.println("4. Cofre para cultivos de Invierno");
        System.out.println("5. Cofre para otros cultivos (Multi-estacional)");
        System.out.println("6. Cofre sin restricciones (acepta todos los cultivos)");
        System.out.print("Seleccione una opción: ");
        int seleccion = scanner.nextInt();
        scanner.nextLine();

        String tipo = inventarioController.getTipoCofrePorSeleccion(seleccion);
        if (!tipo.equals(null)) {
            inventarioController.crearCofre(tipo);
            System.out.println("Cofre creado para cultivos de tipo: " + tipo);
        } else {
            System.out.println("Selección no válida.");
        }
    }

    private static void moverCultivoACofre() {
        System.out.print("Ingrese el nombre del cultivo a mover al cofre: ");
        String nombreCultivo = scanner.nextLine();
        System.out.print("Ingrese el índice del cofre al que desea mover el cultivo: ");
        int indiceCofre = scanner.nextInt();
        scanner.nextLine();

        try {
            inventarioController.moverCultivoACofre(nombreCultivo, indiceCofre);
        } catch (CultivoNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CofreNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CofreIncompatibleException e) {  // Captura la excepción aquí
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void avanzarTiempo() {
        System.out.print("Ingrese el número de días para avanzar: ");
        int dias = scanner.nextInt();
        scanner.nextLine();

        inventarioController.avanzarTiempo(dias);
    }

    private static void ordenarCultivosEnCofre() {
        System.out.println("Seleccione el criterio para ordenar los cultivos en el cofre:");
        System.out.println("1. Nombre del cultivo");
        System.out.println("2. Tipo del cultivo");
        System.out.println("3. Días de crecimiento");
        System.out.println("4. Ascendente por cantidad de cultivos en una casilla");
        System.out.println("5. Descendente por cantidad de cultivos en una casilla");
        System.out.print("Seleccione una opción: ");
        int seleccion = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese el índice del cofre a ordenar: ");
        int indiceCofre = scanner.nextInt();
        scanner.nextLine();

        inventarioController.ordenarCultivosEnCofre(indiceCofre, seleccion);
    }

    private static void buscarCultivoEnCofre() {
        System.out.print("Ingrese el índice del cofre donde desea buscar el cultivo: ");
        int indiceCofre = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese el nombre del cultivo a buscar: ");
        String nombreCultivo = scanner.nextLine();

        inventarioController.buscarCultivoEnCofre(indiceCofre, nombreCultivo);
    }

    private static void listarCultivosEnCofre() {
        System.out.print("Ingrese el índice del cofre que desea listar: ");
        int indiceCofre = scanner.nextInt();
        scanner.nextLine();

        inventarioController.mostrarCultivosEnCofre(indiceCofre);
    }

    private static void guardarCofres() {
        inventarioController.save();
        System.out.println("Datos de los cofres guardados exitosamente.");
    }

    private static void listarCultivosEnInventario() {
        inventarioController.mostrarCultivosInventario();
    }

    private static void plantarCultivo() {
        System.out.print("Ingrese el nombre del cultivo a plantar: ");
        String nombreCultivo = scanner.nextLine();

        inventarioController.plantarCultivo(nombreCultivo);
    }

    private static void cosecharCultivo() {
        System.out.print("Ingrese el nombre del cultivo a cosechar: ");
        String nombreCultivo = scanner.nextLine();

        inventarioController.cosecharCultivo(nombreCultivo);
    }

    private static void listarCultivosPlantados() {
        inventarioController.mostrarCultivosPlantacion();
    }

    private static void retirarCultivoDeCofre() {
        System.out.print("Ingrese el índice del cofre del que desea retirar el cultivo: ");
        int indiceCofre = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese el nombre del cultivo a retirar: ");
        String nombreCultivo = scanner.nextLine();

        try {
            inventarioController.retirarCultivoDeCofre(indiceCofre, nombreCultivo);
            System.out.println("Cultivo retirado del cofre y devuelto al inventario con éxito.");
        } catch (CofreNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (CultivoNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
