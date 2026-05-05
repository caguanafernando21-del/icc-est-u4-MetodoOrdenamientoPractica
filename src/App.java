import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arreglo = {2, 0, -15, 10, 20, -3, -5, 7};

        int opcion;

        do {

            System.out.println("\n===== PROGRAMA DE ORDENAMIENTO =====\n");
            System.out.println("1. Ejecutar ordenamientos");
            System.out.println("2. Salir");
            System.out.print("\nSeleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    System.out.print("\n¿Inserción ascendente? (true/false): ");
                    boolean insercionAsc = sc.nextBoolean();

                    System.out.print("¿Shell ascendente? (true/false): ");
                    boolean shellAsc = sc.nextBoolean();

                    if (insercionAsc) {

                        int[] copiaInsercion = arreglo.clone();

                        Insercion.sort(copiaInsercion, true);
                    }

                    if (shellAsc) {

                        int[] copiaShell = arreglo.clone();

                        Shell.sort(copiaShell, true);
                    }

                    break;

                case 2:

                    System.out.println("\nPrograma finalizado.");
                    break;

                default:

                    System.out.println("\nOpción inválida.");
            }

        } while (opcion != 2);

        sc.close();
    }
}