import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ConvertirMayusculas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Actividad 4: Transformar texto con flujos con búfer ===");
            System.out.print("Archivo de entrada [datos/mensaje.txt]: ");
            String origen = scanner.nextLine().trim();
            if (origen.isEmpty()) {
                origen = "datos/mensaje.txt";
            }

            System.out.print("Archivo de salida [salida/mensaje-mayusculas.txt]: ");
            String destino = scanner.nextLine().trim();
            if (destino.isEmpty()) {
                destino = "salida/mensaje-mayusculas.txt";
            }

            System.out.println("Seleccione transformación:");
            System.out.println("1. Convertir a MAYÚSCULAS (predeterminado)");
            System.out.println("2. Convertir a minúsculas");
            System.out.print("Opción [1]: ");
            String opcion = scanner.nextLine().trim();
            boolean aMinusculas = opcion.equals("2");

            try {
                Path rutaDestino = Path.of(destino);
                if (rutaDestino.getParent() != null) {
                    Files.createDirectories(rutaDestino.getParent());
                }

                int lineasProcesadas = 0;
                try (BufferedReader entrada = new BufferedReader(new FileReader(origen, StandardCharsets.UTF_8));
                     PrintWriter salida = new PrintWriter(new FileWriter(destino, StandardCharsets.UTF_8))) {

                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        String transformada = aMinusculas ? linea.toLowerCase() : linea.toUpperCase();
                        salida.println(transformada);
                        lineasProcesadas++;
                    }
                }

                System.out.println("Archivo transformado correctamente en: " + destino);
                System.out.println("Líneas procesadas: " + lineasProcesadas);

                System.out.print("¿Desea ver el contenido generado? (s/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
                    System.out.println();
                    System.out.println(Files.readString(Path.of(destino), StandardCharsets.UTF_8));
                }
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
            }

            System.out.print("¿Desea transformar otro archivo? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
