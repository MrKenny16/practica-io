import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class CopiarBytes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Actividad 1: Copiar archivo byte por byte ===");
            System.out.print("Ruta de origen [datos/mensaje.txt]: ");
            String origen = scanner.nextLine().trim();
            if (origen.isEmpty()) {
                origen = "datos/mensaje.txt";
            }

            System.out.print("Ruta de destino [salida/copia-bytes.txt]: ");
            String destino = scanner.nextLine().trim();
            if (destino.isEmpty()) {
                destino = "salida/copia-bytes.txt";
            }

            try {
                Path rutaDestino = Path.of(destino);
                if (rutaDestino.getParent() != null) {
                    Files.createDirectories(rutaDestino.getParent());
                }

                long totalBytes = 0;
                try (FileInputStream entrada = new FileInputStream(origen);
                     FileOutputStream salida = new FileOutputStream(destino)) {

                    int dato;
                    while ((dato = entrada.read()) != -1) {
                        salida.write(dato);
                        totalBytes++;
                    }
                }

                System.out.println("Archivo copiado correctamente.");
                System.out.println("Total de bytes copiados: " + totalBytes);
            } catch (IOException e) {
                System.err.println("Error de E/S: " + e.getMessage());
            }

            System.out.print("¿Desea copiar otro archivo por bytes? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
