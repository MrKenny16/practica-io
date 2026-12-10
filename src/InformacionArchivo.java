import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class InformacionArchivo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Actividad 6: Inspeccionar un archivo ===");
            System.out.print("Ingrese la ruta del archivo [datos/mensaje.txt]: ");
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                entrada = "datos/mensaje.txt";
            }

            Path archivo = Path.of(entrada);

            System.out.println("Existe: " + Files.exists(archivo));
            System.out.println("Es archivo: " + Files.isRegularFile(archivo));
            System.out.println("Es directorio: " + Files.isDirectory(archivo));
            System.out.println("Se puede leer: " + Files.isReadable(archivo));
            System.out.println("Se puede escribir: " + Files.isWritable(archivo));

            if (Files.exists(archivo)) {
                try {
                    System.out.println("Tamaño: " + Files.size(archivo) + " bytes");
                    System.out.println("Última modificación: " + Files.getLastModifiedTime(archivo));
                } catch (IOException e) {
                    System.err.println("No fue posible consultar el archivo: " + e.getMessage());
                }
            }

            System.out.print("¿Desea inspeccionar otro archivo? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
