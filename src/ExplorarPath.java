import java.nio.file.Path;
import java.util.Scanner;

public class ExplorarPath {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejecutar(scanner);
    }

    public static void ejecutar(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\n=== Actividad 5: Examinar un Path ===");
            System.out.print("Ingrese una ruta [datos/mensaje.txt]: ");
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                entrada = "datos/mensaje.txt";
            }

            Path ruta = Path.of(entrada);

            System.out.println("Ruta: " + ruta);
            System.out.println("Archivo: " + ruta.getFileName());
            System.out.println("Padre: " + ruta.getParent());
            System.out.println("Número de elementos: " + ruta.getNameCount());
            System.out.println("Es absoluta: " + ruta.isAbsolute());
            System.out.println("Ruta absoluta: " + ruta.toAbsolutePath());
            System.out.println("Ruta normalizada: " + ruta.normalize());

            System.out.print("¿Desea examinar otra ruta? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }
}
