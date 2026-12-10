import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class LeerLineas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Actividad 3: Leer archivo línea por línea ===");
            System.out.print("Ruta del archivo [datos/mensaje.txt]: ");
            String ruta = scanner.nextLine().trim();
            if (ruta.isEmpty()) {
                ruta = "datos/mensaje.txt";
            }

            System.out.print("Filtrar por texto (deje vacío para mostrar todas las líneas): ");
            String filtro = scanner.nextLine().trim();

            try (BufferedReader lector = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8))) {
                String linea;
                int numeroLinea = 1;
                int coincidencias = 0;

                System.out.println();
                while ((linea = lector.readLine()) != null) {
                    if (filtro.isEmpty() || linea.toLowerCase().contains(filtro.toLowerCase())) {
                        System.out.printf("%02d: %s%n", numeroLinea, linea);
                        coincidencias++;
                    }
                    numeroLinea++;
                }

                System.out.println("\nTotal de líneas leídas: " + (numeroLinea - 1));
                if (!filtro.isEmpty()) {
                    System.out.println("Líneas coincidentes: " + coincidencias);
                }
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
            }

            System.out.print("¿Desea leer otro archivo? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
