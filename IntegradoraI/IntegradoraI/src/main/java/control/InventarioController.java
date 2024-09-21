package control;

import exceptions.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import structures.*;
import model.*;

import java.io.BufferedWriter;
import java.io.File;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

import java.time.*;
import java.time.temporal.ChronoUnit;

public class InventarioController {

    private String estacionActual;
    private LocalDate fechaActual;
    private SimpleLinkedListInventario listaInventario;
    private SimpleLinkedListCofre listaCofre;
    private SimpleLinkedListPlantacion listaPlantacion;
    private File data;
    private File listJson;

    public InventarioController() {
        this.fechaActual = LocalDate.now();
        this.estacionActual = determianarEstacion();
        this.listaInventario = new SimpleLinkedListInventario();
        this.listaCofre = new SimpleLinkedListCofre();
        this.listaPlantacion = new SimpleLinkedListPlantacion();
        File projectDir = new File(System.getProperty("user.dir"));
        this.data = new File(projectDir + "/src/main/data");
        this.listJson = new File(data.getAbsolutePath() + "/cofres.json");
    }

    public LocalDate getFechaActual() {
        return fechaActual;
    }

    public void setFechaActual(LocalDate fechaActual) {
        this.fechaActual = fechaActual;
    }

    public String getEstacionActual() {
        estacionActual = determianarEstacion();
        return estacionActual;
    }

    public void setEstacionActual(String estacionActual) {
        this.estacionActual = estacionActual;
    }

    private String determianarEstacion() {
        int mesActualValor = fechaActual.getMonthValue();

        if (mesActualValor == 1 || mesActualValor == 2 || mesActualValor == 12) {
            estacionActual = "Invierno";
        } else if (mesActualValor >= 3 && mesActualValor <= 5) {
            estacionActual = "Primavera";
        } else if (mesActualValor >= 6 && mesActualValor <= 8) {
            estacionActual = "Verano";
        } else {
            estacionActual = "Otono";
        }
        return estacionActual;
    }

    public void avanzarTiempo(int dias) {
        fechaActual = fechaActual.plusDays(dias);
        System.out.println("El tiempo avanzado fue de: " + dias + " días.");
    }

    public Cultivo crearCultivoPorSeleccion(String seleccion) {
        switch (seleccion) {
            case "1.1":
                return new Cultivo(Primavera.AJO.getNombre(), "Primavera");
            case "1.2":
                return new Cultivo(Primavera.ALLIUM_AZUL.getNombre(), "Primavera");
            case "1.3":
                return new Cultivo(Primavera.ARROZ_SIN_MOLER.getNombre(), "Primavera");
            case "1.4":
                return new Cultivo(Primavera.CHIRIVIA.getNombre(), "Primavera");
            case "2.1":
                return new Cultivo(Verano.AMAPOLA.getNombre(), "Verano");
            case "2.2":
                return new Cultivo(Verano.ARANDANO.getNombre(), "Verano");
            case "2.3":
                return new Cultivo(Verano.CARAMBOLA.getNombre(), "Verano");
            case "2.4":
                return new Cultivo(Verano.CHILE.getNombre(), "Verano");
            case "3.1":
                return new Cultivo(Otono.ALCACHOFA.getNombre(), "Otono");
            case "3.2":
                return new Cultivo(Otono.AMARANTO.getNombre(), "Otono");
            case "3.3":
                return new Cultivo(Otono.BAYA_DE_GEMA_DULCE.getNombre(), "Otono");
            case "3.4":
                return new Cultivo(Otono.BERENJENA.getNombre(), "Otono");
            case "4.1":
                return new Cultivo(Invierno.MELON_DE_POLVO.getNombre(), "Invierno");
            case "5.1":
                return new Cultivo(OtrosCultivos.FIBRA_VEGETAL.getNombre(), "Multi-estacional");
            case "5.2":
                return new Cultivo(OtrosCultivos.FRUTA_MILENARIA.getNombre(), "Multi-estacional");
            case "5.3":
                return new Cultivo(OtrosCultivos.FRUTO_QI.getNombre(), "Multi-estacional");
            default:
                return null;
        }
    }

    public void addCultivoAlInventario(Cultivo cultivo) {
        listaInventario.add(cultivo);
    }

    public void mostrarCultivosInventario() {
        listaInventario.mostrarCultivos();
    }

    public String getTipoCofrePorSeleccion(int seleccion) {
        switch (seleccion) {
            case 1:
                return "Primavera";
            case 2:
                return "Verano";
            case 3:
                return "Otono";
            case 4:
                return "Invierno";
            case 5:
                return "Multi-estacional";
            case 6:
                return "Todos los tipos";
            default:
                return null;
        }
    }

    public void crearCofre(String tipo) {
        Cofre newCofre = new Cofre(tipo);
        listaCofre.add(newCofre);
    }

    public void moverCultivoACofre(String nombreCultivo, int indiceCofre) throws CultivoNotFoundException, CofreNotFoundException, CofreIncompatibleException {
        Cultivo cultivo = buscarCultivo(nombreCultivo);
        if (cultivo == null) {
            throw new CultivoNotFoundException("El cultivo no existe en el inventario.");
        }
        Cofre cofre = buscarCofre(indiceCofre);
        if (cofre == null) {
            throw new CofreNotFoundException("El cofre no existe.");
        }
        if (!cofreMismoTipoQueCultivo(cultivo, cofre)) {
            throw new CofreIncompatibleException("El tipo de cofre no corresponde al del cultivo."); // Asegúrate de lanzar esta excepción aquí
        }

        cofre.agregarCultivo(cultivo);
        System.out.println("Cultivo " + nombreCultivo + " movido al cofre #" + indiceCofre);
        eliminarCultivoInventario(nombreCultivo);
    }


    public boolean cofreMismoTipoQueCultivo(Cultivo cultivo, Cofre cofre) {
        String tipoCultivo = cultivo.getTipo();
        String tipoCofre = cofre.getTipo();
        if (tipoCultivo.equals(tipoCofre) || tipoCofre.equals("Todos los tipos")) {
            return true;
        } else {
            return false;
        }
    }

    public Cultivo buscarCultivo(String nombre) {
        Cultivo cultivo = listaInventario.encontrarCultivo(nombre);
        return cultivo;
    }

    public void eliminarCultivoInventario(String nombre) {
        listaInventario.eliminarNodo(nombre);
    }

    public Cofre buscarCofre(int indiceCofre) {
        Cofre cofre = listaCofre.encontrarCofre(indiceCofre);
        return cofre;
    }

    public void ordenarCultivosEnCofre(int indiceCofre, int criterio) {
        Cofre cofre = buscarCofre(indiceCofre);
        if (cofre == null) {
            System.out.println("Cofre no encontrado.");
            return;
        }

        // Convertir la lista enlazada a ArrayList
        List<Cultivo> cultivos = cofre.getListaCofre().toArrayList();

        switch (criterio) {
            case 1:
                Collections.sort(cultivos, Comparadores.porNombre);
                System.out.println("Cultivos ordenados por nombre.");
                break;
            case 2:
                Collections.sort(cultivos, Comparadores.porTipo);
                System.out.println("Cultivos ordenados por tipo.");
                break;
            case 3:
                Collections.sort(cultivos, Comparadores.porDiasCrecimiento);
                System.out.println("Cultivos ordenados por días de crecimiento.");
                break;
            case 4:
                List<NodeAlmacenamientoCofre> nodos = cofre.getListaCofre().toNodeList();
                Collections.sort(nodos, Comparadores.porCantidadAscendente);
                cofre.reconstruirCultivosDesdeNodos(nodos); // Usar el nuevo método de Cofre
                System.out.println("Cultivos ordenados por cantidad ascendente en casilla.");
                return; // Salir del método
            case 5:
                List<NodeAlmacenamientoCofre> nodosDesc = cofre.getListaCofre().toNodeList();
                Collections.sort(nodosDesc, Comparadores.porCantidadDescendente);
                cofre.reconstruirCultivosDesdeNodos(nodosDesc); // Usar el nuevo método de Cofre
                System.out.println("Cultivos ordenados por cantidad descendente en casilla.");
                return; // Salir del método
            default:
                System.out.println("Criterio de ordenación no válido.");
                return;
        }

        // Reconstruir la lista enlazada con el ArrayList ordenado
        cofre.getListaCofre().reconstruirDesdeArrayList(cultivos);
    }


    public void mostrarCultivosEnCofre(int indiceCofre) {
        Cofre cofre = buscarCofre(indiceCofre);
        if (cofre == null) {
            System.out.println("Cofre no encontrado.");
            return;
        }

        System.out.println("Cultivos en el cofre #" + indiceCofre + ":");
        cofre.mostrarCultivosInventario();
    }

    public void buscarCultivoEnCofre(int indiceCofre, String nombreCultivo) {
        Cofre cofre = buscarCofre(indiceCofre);
        if (cofre == null) {
            System.out.println("Cofre no encontrado.");
            return;
        }

        // Asegurar que la lista esté ordenada antes de realizar la búsqueda binaria
        cofre.ordenarCultivosPorNombre();

        // Realizar búsqueda binaria
        int indice = cofre.buscarCultivoPorNombre(nombreCultivo);
        if (indice != -1) {
            System.out.println("Cultivo encontrado en el cofre #" + indiceCofre + " en la posición: " + indice);
        } else {
            System.out.println("Cultivo no encontrado en el cofre #" + indiceCofre);
        }
    }

    public void plantarCultivo(String nombreCultivo){
        Cultivo cultivo = buscarCultivo(nombreCultivo);
        if (cultivo == null) {
            System.out.println("El cultivo no existe en el inventario.");
        }
        boolean cultivoMismaEstacionActual = cultivoMismaEstacionActual(cultivo);
        if (cultivoMismaEstacionActual) {
            listaPlantacion.add(cultivo);
            NodePlantacion nodoPlantacion = listaPlantacion.encontrarNodo(nombreCultivo);
            nodoPlantacion.setFechaPlantacion(fechaActual);
            System.out.println("Cultivo " + nombreCultivo + " plantado exitosamente");
            eliminarCultivoInventario(nombreCultivo);
        } else {
            System.out.println("El cultivo no existe en el inventario o la estacion actual no corresponde a la del cultivo");
        }
    }

    public boolean cultivoMismaEstacionActual(Cultivo cultivo) {
        String estacionCultivo = cultivo.getTipo();
        if (estacionCultivo.equals(this.estacionActual) || estacionCultivo.equals("Multi-estacional")) {
            return true;
        } else {
            return false;
        }
    }

    public void mostrarCultivosPlantacion() {
        listaPlantacion.mostrarCultivos();
    }

    public Cultivo buscarCultivoPlantacion(String nombre) {
        Cultivo cultivo = listaPlantacion.encontrarCultivo(nombre);
        return cultivo;
    }

    public void cosecharCultivo(String nombreCultivo) {
        Cultivo cultivo = buscarCultivoPlantacion(nombreCultivo);
        if (cultivo == null) {
            System.out.println("El cultivo no existe en la plantacion.");
        }

        NodePlantacion nodoPlantacion = listaPlantacion.encontrarNodo(nombreCultivo);
        LocalDate fechaPlantacion = nodoPlantacion.getFechaPlantacion();
        long diasTranscurridosLong = ChronoUnit.DAYS.between(fechaPlantacion, fechaActual);
        int diasCrecimiento = (int) diasTranscurridosLong;
        int diasCrecimientoTotal = cultivo.getDiasCrecimiento() + diasCrecimiento;
        cultivo.setDiasCrecimiento(diasCrecimientoTotal);
        if (diasCrecimientoTotal >= 90) {
            cultivo.setEstado("Marchito");
        }
        nodoPlantacion.setFechaPlantacion(null);

        listaInventario.add(cultivo);
        System.out.println("Cultivo " + nombreCultivo + " cosechado exitosamente");
        System.out.println("Tiempo transcurrido en plantacion: " + diasCrecimiento + " dias.");
        eliminarCultivoPlantacion(nombreCultivo);
    }

    public void eliminarCultivoPlantacion(String nombre) {
        listaPlantacion.eliminarNodo(nombre);
    }

    public void save() {
        Gson gson = new Gson();

        // Convertir la lista de cofres a un ArrayList para la serialización
        List<Cofre> cofres = listaCofre.toArrayList();
        String dataJson = gson.toJson(cofres);

        try {
            // Inicializar los recursos
            createResources();

            // Enlazar la información con el archivo
            FileOutputStream fos = new FileOutputStream(this.listJson);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(fos));

            // Escribir la información
            writer.write(dataJson);
            writer.flush();
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load() {
        Gson gson = new Gson();

        // Verificar si el archivo existe y no está vacío
        if (!listJson.exists() || listJson.length() == 0) {
            System.out.println("No hay datos previos de cofres para cargar.");
            return;  // Salir si no hay datos para cargar
        }

        try {
            FileInputStream fis = new FileInputStream(this.listJson);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));

            StringBuilder data = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                data.append(line);
            }
            reader.close();

            Type listType = new TypeToken<List<Cofre>>() {}.getType();
            List<Cofre> cofres = gson.fromJson(data.toString(), listType);

            // Verificar si la lista de cofres deserializada es nula
            if (cofres == null) {
                System.out.println("No se encontraron cofres en los datos cargados.");
                return;
            }

            // Reconstruir la lista enlazada desde el ArrayList
            listaCofre.reconstruirDesdeArrayList(cofres);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void createResources() throws IOException {
        if (!data.exists()) {
            data.mkdir();
        }
        if (!listJson.exists()) {
            listJson.createNewFile();
        }
    }

    public void retirarCultivoDeCofre(int indiceCofre, String nombreCultivo) throws CofreNotFoundException, CultivoNotFoundException {
        Cofre cofre = buscarCofre(indiceCofre);
        if (cofre == null) {
            throw new CofreNotFoundException("El cofre no existe.");
        }

        // Buscar el cultivo en el cofre
        NodeAlmacenamientoCofre nodoCultivo = cofre.getListaCofre().cultivoMismoTipoEnCasilla(nombreCultivo);
        if (nodoCultivo == null) {
            throw new CultivoNotFoundException("El cultivo no se encontró en el cofre.");
        }

        // Verificar la cantidad de cultivos en la casilla
        if (nodoCultivo.getCantidadCultivo() > 1) {
            // Reducir la cantidad si hay más de uno
            nodoCultivo.setCantidadCultivo(nodoCultivo.getCantidadCultivo() - 1);
            System.out.println("Uno de los cultivos " + nombreCultivo + " retirado del cofre #" + indiceCofre);
        } else {
            // Si solo queda uno, eliminar el nodo de la lista
            cofre.getListaCofre().eliminarNodo(nombreCultivo);
            System.out.println("Cultivo " + nombreCultivo + " retirado del cofre #" + indiceCofre);
        }

        // Devolver el cultivo al inventario
        Cultivo cultivo = nodoCultivo.getCultivo();
        addCultivoAlInventario(cultivo);
    }

}
