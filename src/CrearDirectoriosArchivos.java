import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class CrearDirectoriosArchivos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Parte VII: Crear directorios y archivos ===");
            System.out.print("Ruta del directorio a crear [salida/reportes/procesados]: ");
            String rutaDir = scanner.nextLine().trim();
            if (rutaDir.isEmpty()) {
                rutaDir = "salida/reportes/procesados";
            }

            System.out.print("Nombre del archivo a crear [resultado.txt]: ");
            String nombreArchivo = scanner.nextLine().trim();
            if (nombreArchivo.isEmpty()) {
                nombreArchivo = "resultado.txt";
            }

            try {
                Path directorio = Path.of(rutaDir);
                Files.createDirectories(directorio);

                Path archivo = directorio.resolve(nombreArchivo);
                if (!Files.exists(archivo)) {
                    Files.createFile(archivo);
                    System.out.println("Archivo creado: " + archivo.toAbsolutePath());
                } else {
                    System.out.println("El archivo ya existía: " + archivo.toAbsolutePath());
                }

                System.out.print("¿Desea escribir una línea de texto en el archivo? (s/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                    System.out.print("Escriba el texto: ");
                    String texto = scanner.nextLine();
                    Files.writeString(
                        archivo,
                        texto + System.lineSeparator(),
                        StandardCharsets.UTF_8,
                        StandardOpenOption.APPEND
                    );
                    System.out.println("Texto guardado correctamente.");
                }
            } catch (IOException e) {
                System.err.println("Error de E/S: " + e.getMessage());
            }

            System.out.print("¿Desea crear otro directorio/archivo? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
