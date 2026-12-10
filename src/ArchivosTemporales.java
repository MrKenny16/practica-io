import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ArchivosTemporales {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Parte VIII: Crear archivos y directorios temporales ===");
            System.out.print("Prefijo [dsi-]: ");
            String prefijo = scanner.nextLine().trim();
            if (prefijo.isEmpty()) {
                prefijo = "dsi-";
            }
            if (prefijo.length() < 3) {
                prefijo = "dsi-";
                System.out.println("El prefijo debe tener al menos 3 caracteres. Se usará: " + prefijo);
            }

            System.out.print("Sufijo del archivo [.tmp]: ");
            String sufijo = scanner.nextLine().trim();
            if (sufijo.isEmpty()) {
                sufijo = ".tmp";
            }

            try {
                Path temporal = Files.createTempFile(prefijo, sufijo);
                Path directorioTemporal = Files.createTempDirectory(prefijo);

                System.out.println("Archivo temporal creado: " + temporal);
                System.out.println("Directorio temporal creado: " + directorioTemporal);

                System.out.print("¿Desea escribir un texto de prueba en el archivo temporal? (s/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                    System.out.print("Texto a escribir: ");
                    String texto = scanner.nextLine();
                    Files.writeString(temporal, texto, StandardCharsets.UTF_8);
                    System.out.println("Contenido leído desde el archivo temporal: " + Files.readString(temporal, StandardCharsets.UTF_8));
                }

                System.out.print("¿Desea eliminar los recursos temporales ahora? (s/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                    Files.deleteIfExists(temporal);
                    Files.deleteIfExists(directorioTemporal);
                    System.out.println("Recursos temporales eliminados.");
                }
            } catch (IOException e) {
                System.err.println("Error al manejar temporales: " + e.getMessage());
            }

            System.out.print("¿Desea crear otros recursos temporales? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
