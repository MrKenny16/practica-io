import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String opcion = "";

        while (!opcion.equals("0")) {
            System.out.println("\n================================================");
            System.out.println("  PRÁCTICA DE FLUJOS DE ENTRADA Y SALIDA (JAVA)");
            System.out.println("================================================");
            System.out.println("1. Actividad 1: Copiar archivo byte por byte");
            System.out.println("2. Actividad 2: Copiar archivo por caracteres");
            System.out.println("3. Actividad 3: Leer líneas con BufferedReader");
            System.out.println("4. Actividad 4: Transformar archivo (mayúsculas/minúsculas)");
            System.out.println("5. Actividad 5: Explorar rutas con Path");
            System.out.println("6. Actividad 6: Consultar información con Files");
            System.out.println("7. Parte VII: Crear directorios y archivos");
            System.out.println("8. Parte VIII: Crear archivos temporales");
            System.out.println("9. Parte XI: Sistema de reportes de incidencias");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    CopiarBytes.ejecutar(scanner);
                    break;
                case "2":
                    CopiarCaracteres.ejecutar(scanner);
                    break;
                case "3":
                    LeerLineas.ejecutar(scanner);
                    break;
                case "4":
                    ConvertirMayusculas.ejecutar(scanner);
                    break;
                case "5":
                    ExplorarPath.ejecutar(scanner);
                    break;
                case "6":
                    InformacionArchivo.ejecutar(scanner);
                    break;
                case "7":
                    CrearDirectoriosArchivos.ejecutar(scanner);
                    break;
                case "8":
                    ArchivosTemporales.ejecutar(scanner);
                    break;
                case "9":
                    GeneradorReporteIncidencias.ejecutar(scanner);
                    break;
                case "0":
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }
}
