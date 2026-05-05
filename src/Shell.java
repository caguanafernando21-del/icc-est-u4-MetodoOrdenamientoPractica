
public class Shell {

    public static void sort(int[] array, boolean asc) {

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\nMETODO SHELL\n");

        System.out.println("Arreglo original:\n");

        imprimir(array);

        int salto = array.length / 2;

        while (salto > 0) {

            System.out.println("\nSALTO = " + salto + "\n");

            for (int i = salto; i < array.length; i++) {

                iteraciones++;

                int temp = array[i];
                int j = i;

                System.out.print("I" + iteraciones + "   ");

                imprimirLinea(array);

                System.out.println("\n");

                while (j >= salto) {

                    comparaciones++;

                    boolean cambio;

                    if (asc) {
                        cambio = array[j - salto] > temp;
                    } else {
                        cambio = array[j - salto] < temp;
                    }

                    System.out.printf(
                            "%55s a=%d   b=%d    [a]=%d    [b]=%d    cambio=%s\n",
                            "",
                            j - salto,
                            j,
                            array[j - salto],
                            temp,
                            cambio ? "si" : "no"
                    );

                    if (cambio) {

                        array[j] = array[j - salto];

                        cambios++;

                        j -= salto;

                        System.out.print("\n");

                        System.out.printf("%10s", "");

                        for (int k = 0; k < array.length; k++) {

                            if (k == j + salto) {
                                System.out.printf("%-6d", temp);
                            } else {
                                System.out.printf("%-6d", array[k]);
                            }
                        }

                        System.out.println("\n");

                    } else {
                        break;
                    }
                }

                array[j] = temp;

                System.out.println();
            }

            salto = salto / 2;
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