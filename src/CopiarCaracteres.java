import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class CopiarCaracteres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Actividad 2: Copiar archivo por caracteres ===");
            System.out.print("Ruta de origen [datos/mensaje.txt]: ");
            String origen = scanner.nextLine().trim();
            if (origen.isEmpty()) {
                origen = "datos/mensaje.txt";
            }

            System.out.print("Ruta de destino [salida/copia-caracteres.txt]: ");
            String destino = scanner.nextLine().trim();
            if (destino.isEmpty()) {
                destino = "salida/copia-caracteres.txt";
            }

            try {
                Path rutaDestino = Path.of(destino);
                if (rutaDestino.getParent() != null) {
                    Files.createDirectories(rutaDestino.getParent());
                }

                long totalCaracteres = 0;
                try (FileReader entrada = new FileReader(origen, StandardCharsets.UTF_8);
                     FileWriter salida = new FileWriter(destino, StandardCharsets.UTF_8)) {

                    int caracter;
                    while ((caracter = entrada.read()) != -1) {
                        salida.write(caracter);
                        totalCaracteres++;
                    }
                }

                System.out.println("Archivo copiado por caracteres correctamente.");
                System.out.println("Total de caracteres copiados: " + totalCaracteres);
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
            }

            System.out.print("¿Desea copiar otro archivo por caracteres? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
