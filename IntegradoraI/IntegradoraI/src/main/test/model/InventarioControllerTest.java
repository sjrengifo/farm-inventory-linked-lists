import control.*;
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

    private void setUpCultivoEnInventario(String seleccion){
        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
        inventarioController.addCultivoAlInventario(cultivo);
    }

    private Cultivo setUpCrearCultivoReturn(String seleccion){
        return inventarioController.crearCultivoPorSeleccion(seleccion);
    }

        // Tests para "1. Crear cultivo en inventario"
        @Test
        public void testCrearCultivoEnInventario_ValidSelection() {
            String seleccion = "1.1";
            setUpCultivoEnInventario(seleccion);

            // Verificar que el cultivo está en el inventario
            Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
            assertNotNull(cultivoEnInventario);
        }

        @Test
        public void testCrearCultivoEnInventario_InvalidSelection() {
            // Arrange
            String seleccion = "10"; // Selección inválida
            Cultivo cultivo = setUpCrearCultivoReturn(seleccion);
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

    @Test
    public void testOrdenarCultivosEnCofre_PorDiasCrecimiento() throws Exception {
        // Arrange
        String[] seleccionCultivos = {"1.1", "1.2", "1.3"};
        int[] diasCrecimiento = {5, 3, 7};
        int index = 0;
        for (String seleccion : seleccionCultivos) {
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
            cultivo.setDiasCrecimiento(diasCrecimiento[index++]);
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
        inventarioController.ordenarCultivosEnCofre(0, 3); // 3: ordenar por días de crecimiento

        // Assert
        // Obtener los cultivos del cofre y verificar el orden
        Cofre cofre = inventarioController.buscarCofre(0);
        List<Cultivo> cultivos = cofre.getListaCofre().toArrayList();

        // Esperamos el orden: Allium azul (3), Ajo (5), Arroz sin moler (7)
        assertEquals(3, cultivos.size());
        assertEquals("Allium azul", cultivos.get(0).getNombre());
        assertEquals("Ajo", cultivos.get(1).getNombre());
        assertEquals("Arroz sin moler", cultivos.get(2).getNombre());
    }

    // Tests para "6. Buscar cultivo en un cofre"
    @Test
    public void testBuscarCultivoEnCofre_Found() throws Exception {
        // Arrange
        String seleccionCultivo = "1.1"; // Ajo
        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
        inventarioController.addCultivoAlInventario(cultivo);

        // Crear cofre y mover el cultivo al cofre
        int seleccionCofre = 1;
        String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
        inventarioController.crearCofre(tipoCofre);
        inventarioController.moverCultivoACofre("Ajo", 0);

        // Act
        inventarioController.buscarCultivoEnCofre(0, "Ajo");

        // Assert
        // Verificar que el cultivo fue encontrado
        Cofre cofre = inventarioController.buscarCofre(0);
        int index = cofre.buscarCultivoPorNombre("Ajo");
        assertNotEquals(-1, index);
    }

    @Test
    public void testBuscarCultivoEnCofre_NotFound() throws Exception {
        // Arrange
        // Crear cofre
        int seleccionCofre = 1;
        String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
        inventarioController.crearCofre(tipoCofre);

        // Act
        inventarioController.buscarCultivoEnCofre(0, "Ajo");

        // Assert
        // Verificar que el cultivo no fue encontrado
        Cofre cofre = inventarioController.buscarCofre(0);
        int index = cofre.buscarCultivoPorNombre("Ajo");
        assertEquals(-1, index);
    }

    // Tests para "7. Listar cultivos en un cofre"
    @Test
    public void testListarCultivosEnCofre() throws Exception {
        // Arrange
        String[] seleccionCultivos = {"1.1", "1.2", "1.3"};
        for (String seleccion : seleccionCultivos) {
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
            inventarioController.addCultivoAlInventario(cultivo);
        }

        // Crear cofre y mover los cultivos al cofre
        int seleccionCofre = 1;
        String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
        inventarioController.crearCofre(tipoCofre);
        for (String seleccion : seleccionCultivos) {
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
            String nombreCultivo = cultivo.getNombre();
            inventarioController.moverCultivoACofre(nombreCultivo, 0);
        }

        // Act
        inventarioController.mostrarCultivosEnCofre(0);

        // Assert
        // Verificar que los cultivos están en el cofre
        Cofre cofre = inventarioController.buscarCofre(0);
        List<Cultivo> cultivos = cofre.getListaCofre().toArrayList();
        assertEquals(3, cultivos.size());
    }

    @Test
    public void testListarCultivosEnCofre_CofreVacio() throws Exception {
        // Arrange
        // Crear cofre
        int seleccionCofre = 1;
        String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
        inventarioController.crearCofre(tipoCofre);

        // Act
        inventarioController.mostrarCultivosEnCofre(0);

        // Assert
        // Verificar que el cofre está vacío
        Cofre cofre = inventarioController.buscarCofre(0);
        List<Cultivo> cultivos = cofre.getListaCofre().toArrayList();
        assertEquals(0, cultivos.size());
    }

    // Tests para "8. Listar cultivos plantados"
    @Test
    public void testListarCultivosPlantados() throws Exception {
        // Arrange
        // Crear cultivo y añadirlo al inventario
        String seleccionCultivo = "1.1"; // Ajo
        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
        inventarioController.addCultivoAlInventario(cultivo);

        // Plantar el cultivo
        inventarioController.plantarCultivo("Ajo");

        // Act
        inventarioController.mostrarCultivosPlantacion();

        // Assert
        // Verificar que el cultivo está en la lista de plantación
        Cultivo cultivoPlantado = inventarioController.buscarCultivoPlantacion("Ajo");
        assertNotNull(cultivoPlantado);
        assertEquals("Ajo", cultivoPlantado.getNombre());
    }

    @Test
    public void testListarCultivosPlantados_SinCultivos() {
        // Act
        inventarioController.mostrarCultivosPlantacion();

        // Assert
        // Verificar que la lista está vacía
        Cultivo cultivoPlantado = inventarioController.buscarCultivoPlantacion("Ajo");
        assertNull(cultivoPlantado);
    }

    // Tests para "9. Listar cultivos en inventario"
    @Test
    public void testListarCultivosEnInventario() {
        // Arrange
        // Crear varios cultivos y añadirlos al inventario
        String[] seleccionCultivos = {"1.1", "1.2", "1.3"};
        for (String seleccion : seleccionCultivos) {
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
            inventarioController.addCultivoAlInventario(cultivo);
        }

        // Act
        inventarioController.mostrarCultivosInventario();

        // Assert
        // Verificar que los cultivos están en el inventario
        for (String seleccion : seleccionCultivos) {
            Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccion);
            Cultivo cultivoEnInventario = inventarioController.buscarCultivo(cultivo.getNombre());
            assertNotNull(cultivoEnInventario);
            assertEquals(cultivo.getNombre(), cultivoEnInventario.getNombre());
        }
    }

    @Test
    public void testListarCultivosEnInventario_Vacio() {
        // Act
        inventarioController.mostrarCultivosInventario();

        // Assert
        // Verificar que el inventario está vacío
        Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
        assertNull(cultivoEnInventario);
    }

    // Tests para "10. Plantar cultivo"
    @Test
    public void testPlantarCultivo_Valid() throws Exception {
        // Arrange
        // Crear cultivo y añadirlo al inventario
        String seleccionCultivo = "1.1"; // Ajo
        inventarioController.setEstacionActual("Primavera"); // Establecer estación actual
        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
        inventarioController.addCultivoAlInventario(cultivo);

        // Act
        inventarioController.plantarCultivo("Ajo");

        // Assert
        // Verificar que el cultivo ya no está en el inventario
        Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
        assertNull(cultivoEnInventario);

        // Verificar que el cultivo está en la plantación
        Cultivo cultivoPlantado = inventarioController.buscarCultivoPlantacion("Ajo");
        assertNotNull(cultivoPlantado);
    }

    @Test
    public void testPlantarCultivo_InvalidSeason() {
        // Arrange
        // Crear cultivo y añadirlo al inventario
        String seleccionCultivo = "1.1"; // Ajo
        inventarioController.setEstacionActual("Invierno"); // Estación incompatible
        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
        inventarioController.addCultivoAlInventario(cultivo);

        // Act
        inventarioController.plantarCultivo("Ajo");

        // Assert
        // Verificar que el cultivo sigue en el inventario
        Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
        assertNotNull(cultivoEnInventario);

        // Verificar que el cultivo no está en la plantación
        Cultivo cultivoPlantado = inventarioController.buscarCultivoPlantacion("Ajo");
        assertNull(cultivoPlantado);
    }

    // Tests para "11. Cosechar cultivo"
    @Test
    public void testCosecharCultivo_Valid() throws Exception {
        // Arrange
        // Crear cultivo y añadirlo al inventario
        String seleccionCultivo = "1.1"; // Ajo
        inventarioController.setEstacionActual("Primavera");
        Cultivo cultivo = inventarioController.crearCultivoPorSeleccion(seleccionCultivo);
        inventarioController.addCultivoAlInventario(cultivo);

        // Plantar el cultivo
        inventarioController.plantarCultivo("Ajo");

        // Avanzar el tiempo
        inventarioController.avanzarTiempo(10);

        // Act
        inventarioController.cosecharCultivo("Ajo");

        // Assert
        // Verificar que el cultivo está de vuelta en el inventario
        Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
        assertNotNull(cultivoEnInventario);

        // Verificar que el cultivo ya no está en la plantación
        Cultivo cultivoPlantado = inventarioController.buscarCultivoPlantacion("Ajo");
        assertNull(cultivoPlantado);

        // Verificar que los días de crecimiento se actualizaron
        assertTrue(cultivoEnInventario.getDiasCrecimiento() >= 10);
    }

    @Test
    public void testCosecharCultivo_NotInPlantacion() {
        // Arrange
        // No hay cultivo plantado

        // Act
        inventarioController.cosecharCultivo("Ajo");

        // Assert
        // Verificar que el cultivo no está en el inventario ni en la plantación
        Cultivo cultivoEnInventario = inventarioController.buscarCultivo("Ajo");
        assertNull(cultivoEnInventario);
        Cultivo cultivoPlantado = inventarioController.buscarCultivoPlantacion("Ajo");
        assertNull(cultivoPlantado);
    }

    // Tests para "12. Guardar cofres"
    @Test
    public void testGuardarCofres() {
        // Arrange
        // Crear un cofre
        int seleccionCofre = 1; // Primavera
        String tipoCofre = inventarioController.getTipoCofrePorSeleccion(seleccionCofre);
        inventarioController.crearCofre(tipoCofre);

        // Act
        inventarioController.save();

        // Assert
        // No se lanza excepción, prueba exitosa
    }

    @Test
    public void testGuardarCofres_SinCofres() {
        // Arrange
        // No hay cofres creados

        // Act
        inventarioController.save();

        // Assert
        // Maneja correctamente la ausencia de cofres
    }

    // Tests para "13. Avanzar tiempo"
    @Test
    public void testAvanzarTiempo_PositiveDays() {
        // Arrange
        LocalDate fechaInicial = inventarioController.getFechaActual();

        // Act
        inventarioController.avanzarTiempo(10);

        // Assert
        LocalDate fechaFinal = inventarioController.getFechaActual();
        assertEquals(fechaInicial.plusDays(10), fechaFinal);
    }

    @Test
    public void testAvanzarTiempo_NegativeDays() {
        // Arrange
        LocalDate fechaInicial = inventarioController.getFechaActual();

        // Act
        inventarioController.avanzarTiempo(-5);

        // Assert
        LocalDate fechaFinal = inventarioController.getFechaActual();
        assertEquals(fechaInicial.minusDays(5), fechaFinal);
    }
}
