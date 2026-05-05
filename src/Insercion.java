public class Insercion {
 public static void sort(int[] array, boolean asc) {

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n METODO INSERCION\n");

        System.out.println("Arreglo principal:\n");

        imprimir(array);

        System.out.println();

        for (int i = 1; i < array.length; i++) {

            iteraciones++;

            int clave = array[i];
            int j = i - 1;

            System.out.print("I" + iteraciones + "   ");

            imprimirLinea(array);

            System.out.println("\n");

            while (j >= 0) {

                comparaciones++;

                boolean cambio;

                if (asc) {
                    cambio = array[j] > clave;
                } else {
                    cambio = array[j] < clave;
                }

                System.out.printf(
                        "%55s a=%d   b=%d    [a]=%d    [b]=%d    cambio=%s\n",
                        "",
                        j,
                        j + 1,
                        array[j],
                        clave,
                        cambio ? "si" : "no"
                );

                if (cambio) {

                    array[j + 1] = array[j];

                    cambios++;

                    j--;

                    System.out.print("\n");

                    System.out.printf("%10s", "");

                    for (int k = 0; k < array.length; k++) {

                        if (k == j + 1) {
                            System.out.printf("%-6d", clave);
                        } else {
                            System.out.printf("%-6d", array[k]);
                        }
                    }

                    System.out.println("\n");

                } else {
                    break;
                }
            }

            array[j + 1] = clave;

            System.out.println();
        }

        System.out.print("end  ");

        imprimirLinea(array);

        System.out.println("\n");

        System.out.println("COMPARACIONES = " + comparaciones);
        System.out.println("ITERACIONES   = " + iteraciones);
        System.out.println("CAMBIOS       = " + cambios);
    }

    public static void imprimir(int[] array) {

        for (int num : array) {
            System.out.printf("%-6d", num);
        }

        System.out.println();
    }

    public static void imprimirLinea(int[] array) {

        for (int num : array) {
            System.out.printf("%-6d", num);
        }
    }
}
