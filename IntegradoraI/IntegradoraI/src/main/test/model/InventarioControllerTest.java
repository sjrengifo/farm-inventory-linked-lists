import control.InventarioController;
import model.*;
import structures.*;
import exceptions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InventarioControllerTest {
        private InventarioController inventarioController;

        @BeforeEach
        public void setUp() {
            inventarioController = new InventarioController();
        }

        // Tests para "1. Crear cultivo en inventario"
        @Test
        public void testCrearCultivoEnInventario_ValidSelection() {
            // Arrange
            String seleccion = "1.1"; // Ajo

            // Act
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
            inventarioController.addCultivoAlInventario(cultivo);

            // Assert
            assertNotNull(cultivo);
            assertEquals("Ajo", cultivo.getNombre());
            // Verificar que el cultivo está en el inventario
            Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
            assertNotNull(cultivoEnInventario);
        }

        @Test
        public void testCrearCultivoEnInventario_InvalidSelection() {
            // Arrange
            String seleccion = "99.99"; // Selección inválida

            // Act
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);

            // Assert
            assertNull(cultivo);
        }

        // Tests para "2. Crear un nuevo cofre"
        @Test
        public void testCrearCofre_ValidSelection() {
            // Arrange
            int seleccion = 1; // Cofre para Primavera

            // Act
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccion);
            inventarioController.crearCofre(tipoCofre);

            // Assert
            assertNotNull(tipoCofre);
            assertEquals("Primavera", tipoCofre);
            // Verificar que el cofre fue creado
            Cofre cofre = inventarioController.buscarCofre(0);
            assertNotNull(cofre);
            assertEquals("Primavera", cofre.getTipo());
        }

        @Test
        public void testCrearCofre_InvalidSelection() {
            // Arrange
            int seleccion = 99; // Selección inválida

            // Act
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccion);

            // Assert
            assertNull(tipoCofre);
        }

        // Tests para "3. Mover cultivo al cofre"
        @Test
        public void testMoverCultivoACofre_Valid() throws Exception {
            // Arrange
            // Crear un cultivo y añadirlo al inventario
            String seleccionCultivo = "1.1"; // Ajo
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
            inventarioController.addCultivoAlInventario(cultivo);

            // Crear un cofre compatible con el cultivo
            int seleccionCofre = 1; // Cofre para Primavera
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
            inventarioController.crearCofre(tipoCofre);

            // Act
            inventarioController.moverCultivoACofre("Ajo", 0);

            // Assert
            // Verificar que el cultivo ya no está en el inventario
            Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
            assertNull(cultivoEnInventario);

            // Verificar que el cultivo está en el cofre
            Cofre cofre = inventarioController.buscarCofre(0);
            assertNotNull(cofre);
            NodeAlmacenamientoCofre node = cofre.getListaCofre().cultivoMismoTipoEnCasilla("Ajo");
            assertNotNull(node);
            assertEquals("Ajo", node.getCultivo().getNombre());
        }

        @Test
        public void testMoverCultivoACofre_CultivoNotFound() {
            // Arrange
            // Crear un cofre
            int seleccionCofre = 1; // Cofre para Primavera
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
            inventarioController.crearCofre(tipoCofre);

            // Act & Assert
            Exception exception = assertThrows(CultivoNotFoundException.class, () -> {
                inventarioController.moverCultivoACofre("Ajo", 0);
            });

            assertEquals("El cultivo no existe en el inventario.", exception.getMessage());
        }

        @Test
        public void testMoverCultivoACofre_CofreNotFound() throws Exception {
            // Arrange
            // Crear un cultivo y añadirlo al inventario
            String seleccionCultivo = "1.1"; // Ajo
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
            inventarioController.addCultivoAlInventario(cultivo);

            // Act & Assert
            Exception exception = assertThrows(CofreNotFoundException.class, () -> {
                inventarioController.moverCultivoACofre("Ajo", 99); // Índice de cofre inválido
            });

            assertEquals("El cofre no existe.", exception.getMessage());
        }

        @Test
        public void testMoverCultivoACofre_CofreIncompatible() throws Exception {
            // Arrange
            // Crear un cultivo y añadirlo al inventario
            String seleccionCultivo = "1.1"; // Ajo (Primavera)
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
            inventarioController.addCultivoAlInventario(cultivo);

            // Crear un cofre de tipo diferente
            int seleccionCofre = 2; // Cofre para Verano
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
            inventarioController.crearCofre(tipoCofre);

            // Act & Assert
            Exception exception = assertThrows(CofreIncompatibleException.class, () -> {
                inventarioController.moverCultivoACofre("Ajo", 0); // Intentar mover al cofre 0 (Verano)
            });

            assertEquals("El tipo de cofre no corresponde al del cultivo.", exception.getMessage());
        }

        // Tests para "4. Retirar cultivo de un cofre"
        @Test
        public void testRetirarCultivoDeCofre_Valid() throws Exception {
            // Arrange
            // Crear un cultivo y añadirlo al inventario
            String seleccionCultivo = "1.1"; // Ajo
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
            inventarioController.addCultivoAlInventario(cultivo);

            // Crear un cofre compatible y mover el cultivo al cofre
            int seleccionCofre = 1; // Cofre para Primavera
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
            inventarioController.crearCofre(tipoCofre);
            inventarioController.moverCultivoACofre("Ajo", 0);

            // Act
            inventarioController.retirarCultivoDeCofre(0, "Ajo");

            // Assert
            // Verificar que el cultivo está de vuelta en el inventario
            Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
            assertNotNull(cultivoEnInventario);
            assertEquals("Ajo", cultivoEnInventario.getNombre());

            // Verificar que el cultivo ya no está en el cofre
            Cofre cofre = inventarioController.buscarCofre(0);
            assertNotNull(cofre);
            NodeAlmacenamientoCofre node = cofre.getListaCofre().cultivoMismoTipoEnCasilla("Ajo");
            assertNull(node);
        }

        @Test
        public void testRetirarCultivoDeCofre_CultivoNotFound() throws Exception {
            // Arrange
            // Crear un cofre
            int seleccionCofre = 1; // Cofre para Primavera
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
            inventarioController.crearCofre(tipoCofre);

            // Act & Assert
            Exception exception = assertThrows(CultivoNotFoundException.class, () -> {
                inventarioController.retirarCultivoDeCofre(0, "Ajo"); // Cultivo no está en el cofre
            });

            assertEquals("El cultivo no se encontró en el cofre.", exception.getMessage());
        }

        @Test
        public void testRetirarCultivoDeCofre_CofreNotFound() {
            // Act & Assert
            Exception exception = assertThrows(CofreNotFoundException.class, () -> {
                inventarioController.retirarCultivoDeCofre(99, "Ajo"); // Índice de cofre inválido
            });

            assertEquals("El cofre no existe.", exception.getMessage());
        }

        // Tests para "5. Ordenar cultivos en un cofre"
        @Test
        public void testOrdenarCultivosEnCofre_PorNombre() throws Exception {
            // Arrange
            // Crear varios cultivos y añadirlos al cofre
            String[] seleccionCultivos = {"1.1", "1.2", "1.3"};
            for (String seleccion : seleccionCultivos) {
                Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
                inventarioController.addCultivoAlInventario(cultivo);
            }

            // Crear un cofre y mover los cultivos al cofre
            int seleccionCofre = 1; // Primavera
            String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
            inventarioController.crearCofre(tipoCofre);
            for (String seleccion : seleccionCultivos) {
                Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
                String nombreCultivo = cultivo.getNombre();
                inventarioController.moverCultivoACofre(nombreCultivo, 0);
            }

            // Act
            inventarioController.ordenarCultivosEnCofre(0, 1); // 1: ordenar por nombre

            // Assert
            // Obtener los cultivos del cofre y verificar el orden
            Cofre cofre = inventarioController.buscarCofre(0);
            List<Cultivo> cultivos = cofre.getListaCofre().toArrayList();

            assertEquals(3, cultivos.size());
            assertEquals("Ajo", cultivos.get(0).getNombre());
            assertEquals("Allium azul", cultivos.get(1).getNombre());
            assertEquals("Arroz sin moler", cultivos.get(2).getNombre());
        }
    }
