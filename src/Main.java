import excepciones.DatosInvalidosException;
import excepciones.ReparacionException;
import modelo.Tecnico;
import modelo.dispositivo.ComputadoraPortatil;
import modelo.dispositivo.Dispositivo;
import modelo.dispositivo.TelefonoMovil;
import modelo.orden.OrdenReparacion;
import servicio.CalculadorCosto;
import servicio.CalculoCostoPorDispositivo;
import servicio.DiagnosticoEstandar;
import servicio.EstrategiaDiagnostico;
import servicio.Repositorio;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Repositorio<Tecnico> repositorioTecnicos = new Repositorio<>();
    private static final EstrategiaDiagnostico estrategiaDiagnostico = new DiagnosticoEstandar();
    private static final CalculadorCosto calculadorCosto = new CalculoCostoPorDispositivo();

    private static Dispositivo dispositivoRegistrado = null;
    private static OrdenReparacion ordenActiva = null;
    private static int contadorOrdenes = 1001;

    public static void main(String[] args) {
        inicializarTecnicos();
        boolean salir = false;

        System.out.println("=== SISTEMA DE PROCESAMIENTO DE REPARACIONES TECNOLÓGICAS ===");

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Seleccione una opción: ");

            try {
                switch (opcion) {
                    case 1 -> registrarDispositivo();
                    case 2 -> crearOrdenReparacion();
                    case 3 -> asociarTecnico();
                    case 4 -> registrarDiagnostico();
                    case 5 -> procesarReparacion();
                    case 6 -> consultarOrden();
                    case 7 -> entregarDispositivo();
                    case 8 -> {
                        salir = true;
                        System.out.println("Finalizando aplicación. ¡Hasta luego!");
                    }
                    default -> System.out.println("[Error] Opción no válida. Intente entre 1 y 8.");
                }
            } catch (ReparacionException e) {
                System.out.println("\n[AVISO DEL SISTEMA] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR INESPERADO] Ocurrió un problema con los datos ingresados: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void inicializarTecnicos() {
        repositorioTecnicos.agregar(new Tecnico("TEC-01", "Luis Gonzalez", "Hardware y Microsoldadura"));
        repositorioTecnicos.agregar(new Tecnico("TEC-02", "Víctor Rodrigues", "Dispositivos Móviles y Pantallas"));
        repositorioTecnicos.agregar(new Tecnico("TEC-03", "Luis Moreno", "Sistemas Operativos y Laptops"));
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Registrar datos del dispositivo recibido");
        System.out.println("2. Crear orden de reparación");
        System.out.println("3. Asociar técnico responsable");
        System.out.println("4. Registrar diagnóstico del dispositivo");
        System.out.println("5. Procesar reparación");
        System.out.println("6. Consultar estado actual de la orden");
        System.out.println("7. Marcar dispositivo como entregado");
        System.out.println("8. Finalizar aplicación");
    }

    private static void registrarDispositivo() throws DatosInvalidosException {
        if (ordenActiva != null && ordenActiva.getEstadoActual().name().equals("ENTREGADO") == false) {
            System.out.println("[Aviso] Ya existe una orden en curso. Si registra un nuevo dispositivo, deberá crear una nueva orden.");
        }

        System.out.println("\n--- REGISTRO DE DISPOSITIVO ---");
        System.out.println("1. Computadora Portátil");
        System.out.println("2. Teléfono Móvil");
        int tipo = leerEntero("Seleccione el tipo de dispositivo: ");

        if (tipo != 1 && tipo != 2) {
            throw new DatosInvalidosException("Tipo de dispositivo no soportado.");
        }

        String serie = leerTexto("Número de serie: ");
        String marca = leerTexto("Marca: ");
        String modelo = leerTexto("Modelo: ");

        if (tipo == 1) {
            String so = leerTexto("Sistema Operativo (ej. Windows 11, macOS): ");
            int ram = leerEntero("Memoria RAM (GB): ");
            dispositivoRegistrado = new ComputadoraPortatil(serie, marca, modelo, so, ram);
        } else {
            String imei = leerTexto("IMEI: ");
            boolean pantallaDanada = leerBooleano("¿La pantalla táctil está dañada? (s/n): ");
            dispositivoRegistrado = new TelefonoMovil(serie, marca, modelo, imei, pantallaDanada);
        }

        System.out.println("[OK] Dispositivo registrado exitosamente: " + dispositivoRegistrado);
    }

    private static void crearOrdenReparacion() throws DatosInvalidosException {
        if (dispositivoRegistrado == null) {
            throw new DatosInvalidosException("Primero debe registrar un dispositivo (Opción 1) antes de crear la orden.");
        }
        System.out.println("\n--- CREACIÓN DE ORDEN DE REPARACIÓN ---");
        String propietario = leerTexto("Nombre del propietario: ");
        String falla = leerTexto("Descripción de la falla reportada por el cliente: ");

        String idOrden = "ORD-" + (contadorOrdenes++);
        ordenActiva = new OrdenReparacion(idOrden, propietario, dispositivoRegistrado, falla);
        // Se limpia la referencia temporal para evitar reutilizar el mismo objeto dispositivo en otra orden
        dispositivoRegistrado = null;

        System.out.println("[OK] Orden creada exitosamente con ID: " + ordenActiva.getIdOrden());
    }

    private static void asociarTecnico() throws ReparacionException {
        validarOrdenExistente();
        System.out.println("\n--- ASIGNACIÓN DE TÉCNICO ---");
        for (int i = 0; i < repositorioTecnicos.cantidad(); i++) {
            System.out.println((i + 1) + ". " + repositorioTecnicos.obtenerPorIndice(i));
        }
        int seleccion = leerEntero("Seleccione el número del técnico: ") - 1;
        Tecnico elegido = repositorioTecnicos.obtenerPorIndice(seleccion);

        ordenActiva.asignarTecnico(elegido);
        System.out.println("[OK] Técnico asignado: " + elegido.getNombre());
    }

    private static void registrarDiagnostico() throws ReparacionException {
        validarOrdenExistente();
        System.out.println("\n--- REGISTRO DE DIAGNÓSTICO ---");
        String hallazgos = leerTexto("Ingrese el diagnóstico técnico detallado: ");
        ordenActiva.registrarDiagnostico(hallazgos, estrategiaDiagnostico);
        System.out.println("[OK] Diagnóstico registrado. Estado actual: " + ordenActiva.getEstadoActual().getDescripcion());
    }

    private static void procesarReparacion() throws ReparacionException {
        validarOrdenExistente();
        System.out.println("\n--- PROCESAR REPARACIÓN ---");
        double costoRepuestos = leerDouble("Ingrese el costo de repuestos utilizados ($0 si no aplica): ");
        ordenActiva.procesarReparacion(calculadorCosto, costoRepuestos);
        System.out.printf("[OK] Reparación completada. Costo total (con IVA): $%.2f%n", ordenActiva.getCostoReparacion());
    }

    private static void consultarOrden() throws DatosInvalidosException {
        validarOrdenExistente();
        System.out.println(ordenActiva.generarResumenConsulta());
    }

    private static void entregarDispositivo() throws ReparacionException {
        validarOrdenExistente();
        ordenActiva.marcarComoEntregada();
        System.out.println("[OK] Dispositivo marcado como ENTREGADO. El ciclo de la orden " + ordenActiva.getIdOrden() + " ha finalizado.");
    }

    private static void validarOrdenExistente() throws DatosInvalidosException {
        if (ordenActiva == null) {
            throw new DatosInvalidosException("No existe una orden de reparación activa. Cree una primero (Opción 2).");
        }
    }

    // Métodos auxiliares de lectura segura
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[Error] Por favor, ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[Error] Por favor, ingrese un monto numérico válido.");
            }
        }
    }

    private static boolean leerBooleano(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String resp = scanner.nextLine().trim().toLowerCase();
            if (resp.equals("s") || resp.equals("si") || resp.equals("sí")) return true;
            if (resp.equals("n") || resp.equals("no")) return false;
            System.out.println("[Error] Responda 's' para Sí o 'n' para No.");
        }
    }
}
