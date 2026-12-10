import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class GeneradorReporteIncidencias {

    public static void main(String[] args) {
        if (args.length > 0) {
            Path entrada = Path.of(args[0]);
            if (Files.isDirectory(entrada)) {
                procesarDirectorio(entrada, Path.of("mesa-ayuda", "salida", "reportes"));
            } else {
                procesarArchivo(entrada, Path.of("mesa-ayuda", "salida", "reportes"));
            }
            return;
        }

        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String opcion = "";

        while (!opcion.equals("0")) {
            System.out.println("\n=== Sistema de Generación de Reportes de Incidencias ===");
            System.out.println("1. Procesar un archivo de incidencias");
            System.out.println("2. Procesar carpeta completa con patrón *.txt (Reto adicional)");
            System.out.println("3. Agregar nueva incidencia a un archivo");
            System.out.println("4. Ver reporte generado");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Ruta del archivo [mesa-ayuda/entrada/incidencias.txt]: ");
                    String rutaArchivo = scanner.nextLine().trim();
                    if (rutaArchivo.isEmpty()) {
                        rutaArchivo = "mesa-ayuda/entrada/incidencias.txt";
                    }
                    procesarArchivo(Path.of(rutaArchivo), Path.of("mesa-ayuda", "salida", "reportes"));
                    break;
                case "2":
                    System.out.print("Ruta del directorio [mesa-ayuda/entrada-lote]: ");
                    String rutaDir = scanner.nextLine().trim();
                    if (rutaDir.isEmpty()) {
                        rutaDir = "mesa-ayuda/entrada-lote";
                    }
                    procesarDirectorio(Path.of(rutaDir), Path.of("mesa-ayuda", "salida", "reportes"));
                    break;
                case "3":
                    agregarIncidencia(scanner);
                    break;
                case "4":
                    verReportes(scanner);
                    break;
                case "0":
                    System.out.println("Saliendo del sistema de incidencias.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public static void procesarArchivo(Path archivoEntrada, Path directorioSalida) {
        if (!Files.exists(archivoEntrada) || !Files.isRegularFile(archivoEntrada)) {
            System.err.println("El archivo no existe o no es un archivo regular: " + archivoEntrada);
            return;
        }

        mostrarInfoArchivo(archivoEntrada);

        int total = 0;
        int altas = 0;
        int medias = 0;
        int bajas = 0;
        List<String> resumenAltas = new ArrayList<>();

        try {
            Files.createDirectories(directorioSalida);
            Path archivoReporte = directorioSalida.resolve("reporte-incidencias.txt");
            Path archivoAltas = directorioSalida.resolve("incidencias-alta.txt");

            try (
                BufferedReader lector = Files.newBufferedReader(archivoEntrada, StandardCharsets.UTF_8);
                PrintWriter reporte = new PrintWriter(Files.newBufferedWriter(archivoReporte, StandardCharsets.UTF_8));
                PrintWriter reporteAltas = new PrintWriter(Files.newBufferedWriter(archivoAltas, StandardCharsets.UTF_8))
            ) {
                String linea;
                while ((linea = lector.readLine()) != null) {
                    if (linea.trim().isEmpty()) {
                        continue;
                    }

                    String[] partes = linea.split("\\|");
                    if (partes.length < 3) {
                        continue;
                    }

                    String id = partes[0].trim();
                    String descripcion = partes[1].trim();
                    String prioridad = partes[2].trim().toUpperCase();

                    total++;
                    if (prioridad.equals("ALTA")) {
                        altas++;
                        resumenAltas.add(id + " - " + descripcion);
                        reporteAltas.println(id + "|" + descripcion + "|" + prioridad);
                    } else if (prioridad.equals("MEDIA")) {
                        medias++;
                    } else if (prioridad.equals("BAJA")) {
                        bajas++;
                    }
                }

                escribirReporte(
                    reporte,
                    archivoEntrada.getFileName().toString(),
                    total,
                    altas,
                    medias,
                    bajas,
                    resumenAltas
                );
            }

            System.out.println("Reporte generado en: " + archivoReporte.toAbsolutePath());
            System.out.println("Incidencias de alta prioridad en: " + archivoAltas.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        }
    }

    public static void procesarDirectorio(Path directorioEntrada, Path directorioSalida) {
        if (!Files.exists(directorioEntrada) || !Files.isDirectory(directorioEntrada)) {
            System.err.println("El directorio no existe: " + directorioEntrada);
            return;
        }

        List<Path> archivosTxt = new ArrayList<>();
        try (DirectoryStream<Path> flujo = Files.newDirectoryStream(directorioEntrada, "*.txt")) {
            for (Path archivo : flujo) {
                if (Files.isRegularFile(archivo)) {
                    archivosTxt.add(archivo);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al explorar el directorio: " + e.getMessage());
            return;
        }

        Collections.sort(archivosTxt);

        if (archivosTxt.isEmpty()) {
            System.out.println("No se encontraron archivos *.txt en: " + directorioEntrada);
            return;
        }

        int total = 0;
        int altas = 0;
        int medias = 0;
        int bajas = 0;
        List<String> resumenAltas = new ArrayList<>();
        List<String> nombresProcesados = new ArrayList<>();

        try {
            Files.createDirectories(directorioSalida);
            Path archivoReporte = directorioSalida.resolve("reporte-consolidado.txt");
            Path archivoAltas = directorioSalida.resolve("incidencias-alta-consolidado.txt");

            try (
                PrintWriter reporte = new PrintWriter(Files.newBufferedWriter(archivoReporte, StandardCharsets.UTF_8));
                PrintWriter reporteAltas = new PrintWriter(Files.newBufferedWriter(archivoAltas, StandardCharsets.UTF_8))
            ) {
                for (Path archivo : archivosTxt) {
                    mostrarInfoArchivo(archivo);
                    nombresProcesados.add(archivo.getFileName().toString());

                    try (BufferedReader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
                        String linea;
                        while ((linea = lector.readLine()) != null) {
                            if (linea.trim().isEmpty()) {
                                continue;
                            }

                            String[] partes = linea.split("\\|");
                            if (partes.length < 3) {
                                continue;
                            }

                            String id = partes[0].trim();
                            String descripcion = partes[1].trim();
                            String prioridad = partes[2].trim().toUpperCase();

                            total++;
                            if (prioridad.equals("ALTA")) {
                                altas++;
                                resumenAltas.add(id + " - " + descripcion);
                                reporteAltas.println(id + "|" + descripcion + "|" + prioridad);
                            } else if (prioridad.equals("MEDIA")) {
                                medias++;
                            } else if (prioridad.equals("BAJA")) {
                                bajas++;
                            }
                        }
                    }
                }

                escribirReporte(
                    reporte,
                    String.join(", ", nombresProcesados),
                    total,
                    altas,
                    medias,
                    bajas,
                    resumenAltas
                );
            }

            System.out.println("Archivos *.txt procesados: " + archivosTxt.size());
            System.out.println("Reporte consolidado generado en: " + archivoReporte.toAbsolutePath());
            System.out.println("Incidencias altas consolidadas en: " + archivoAltas.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        }
    }

    private static void mostrarInfoArchivo(Path archivo) {
        try {
            System.out.println("\n--- Información del archivo ---");
            System.out.println("Nombre: " + archivo.getFileName());
            System.out.println("Ruta absoluta: " + archivo.toAbsolutePath());
            System.out.println("Tamaño: " + Files.size(archivo) + " bytes");
            System.out.println("Última modificación: " + Files.getLastModifiedTime(archivo));
        } catch (IOException e) {
            System.err.println("No se pudo obtener la información del archivo: " + e.getMessage());
        }
    }

    private static void escribirReporte(
        PrintWriter reporte,
        String archivoProcesado,
        int total,
        int altas,
        int medias,
        int bajas,
        List<String> resumenAltas
    ) {
        reporte.println("REPORTE DE INCIDENCIAS");
        reporte.println("======================");
        reporte.println();
        reporte.println("Archivo procesado: " + archivoProcesado);
        reporte.println();
        reporte.println("Total de incidencias: " + total);
        reporte.println();
        reporte.println("Prioridad ALTA: " + altas);
        reporte.println("Prioridad MEDIA: " + medias);
        reporte.println("Prioridad BAJA: " + bajas);
        reporte.println();
        reporte.println("INCIDENCIAS DE ALTA PRIORIDAD");
        reporte.println("--");
        reporte.println();
        for (String item : resumenAltas) {
            reporte.println(item);
        }
    }

    private static void agregarIncidencia(Scanner scanner) {
        System.out.print("Archivo de incidencias [mesa-ayuda/entrada/incidencias.txt]: ");
        String ruta = scanner.nextLine().trim();
        if (ruta.isEmpty()) {
            ruta = "mesa-ayuda/entrada/incidencias.txt";
        }

        System.out.print("ID de incidencia (ej. INC-007): ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("El ID no puede estar vacío.");
            return;
        }

        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        System.out.print("Prioridad (ALTA/MEDIA/BAJA): ");
        String prioridad = scanner.nextLine().trim().toUpperCase();
        if (!prioridad.equals("ALTA") && !prioridad.equals("MEDIA") && !prioridad.equals("BAJA")) {
            System.out.println("Prioridad inválida. Debe ser ALTA, MEDIA o BAJA.");
            return;
        }

        Path archivo = Path.of(ruta);
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            String registro = id + "|" + descripcion + "|" + prioridad + System.lineSeparator();
            Files.writeString(
                archivo,
                registro,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
            System.out.println("Incidencia agregada correctamente a: " + archivo);
        } catch (IOException e) {
            System.err.println("Error al agregar incidencia: " + e.getMessage());
        }
    }

    private static void verReportes(Scanner scanner) {
        System.out.println("1. reporte-incidencias.txt");
        System.out.println("2. incidencias-alta.txt");
        System.out.println("3. reporte-consolidado.txt");
        System.out.println("4. incidencias-alta-consolidado.txt");
        System.out.print("Seleccione el archivo a mostrar [1]: ");
        String seleccion = scanner.nextLine().trim();

        String nombre;
        switch (seleccion) {
            case "2":
                nombre = "incidencias-alta.txt";
                break;
            case "3":
                nombre = "reporte-consolidado.txt";
                break;
            case "4":
                nombre = "incidencias-alta-consolidado.txt";
                break;
            default:
                nombre = "reporte-incidencias.txt";
        }

        Path archivo = Path.of("mesa-ayuda", "salida", "reportes", nombre);
        if (!Files.exists(archivo)) {
            System.out.println("El archivo aún no ha sido generado: " + archivo);
            return;
        }

        try {
            System.out.println("\n--- Contenido de " + nombre + " ---");
            System.out.println(Files.readString(archivo, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.err.println("Error al leer el reporte: " + e.getMessage());
        }
    }
}
