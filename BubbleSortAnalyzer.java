import java.util.InputMismatchException;
import java.util.Scanner;

public class BubbleSortAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = 0;

        System.out.println("=================================");
        System.out.println("LABORATORIO DE ALGORITMOS");
        System.out.println("Algoritmo: Bubble Sort");
        System.out.println("=================================");

        // 1️⃣ Validación del tamaño del array
        while (true) {
            try {
                System.out.print("Ingrese el tamaño del arreglo (entero positivo): ");
                n = scanner.nextInt();

                if (n <= 0) {
                    System.out.println("El tamaño debe ser mayor que 0.");
                    continue;
                }

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero.");
                scanner.next();
            }
        }

        int[] array = new int[n];

        // 2️⃣ Solicitar datos al usuario
        System.out.println("\nIngrese los elementos del arreglo:");

        for (int i = 0; i < n; i++) {

            while (true) {
                try {
                    System.out.print("Elemento [" + i + "]: ");
                    array[i] = scanner.nextInt();
                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Error: Debe ingresar un número entero.");
                    scanner.next();
                }
            }
        }

        System.out.println("\nArray original:");
        printArray(array);

        // Métricas
        long comparisons = 0;
        long swaps = 0;
        long cycles = 0;

        boolean swapped;

        // Medición de tiempo
        long startTime = System.nanoTime();

        int nLength = array.length;

        // 3️⃣ Bubble Sort
        for (int i = 0; i < nLength - 1; i++) {

            swapped = false;
            cycles++;

            for (int j = 0; j < nLength - i - 1; j++) {

                comparisons++;

                if (array[j] > array[j + 1]) {

                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                    swaps++;
                    swapped = true;
                }
            }

            // 4️⃣ Mostrar actualización en cada ciclo
            System.out.println("\nCiclo #" + cycles);
            System.out.print("Estado del array: ");
            printArray(array);

            System.out.println("Comparaciones acumuladas: " + comparisons);
            System.out.println("Swaps acumulados: " + swaps);

            if (!swapped) {
                System.out.println("El arreglo ya está ordenado. Terminación anticipada.");
                break;
            }
        }

        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        // 7️⃣ Resultados finales
        System.out.println("\n=================================");
        System.out.println("RESULTADOS FINALES");
        System.out.println("=================================");

        System.out.print("Array ordenado: ");
        printArray(array);

        System.out.println("\nMétricas del algoritmo:");
        System.out.println("Ciclos ejecutados: " + cycles);
        System.out.println("Comparaciones totales: " + comparisons);
        System.out.println("Swaps totales: " + swaps);

        // Complejidad teórica
        long theoreticalComparisons = (long) n * (n - 1) / 2;

        System.out.println("\nAnálisis de complejidad:");
        System.out.println("Comparaciones teóricas peor caso (n*(n-1)/2): " + theoreticalComparisons);
        System.out.println("Comparaciones reales ejecutadas: " + comparisons);

        double efficiency = ((double) comparisons / theoreticalComparisons) * 100;

        System.out.printf("Porcentaje respecto al peor caso: %.2f%%\n", efficiency);

        System.out.println("\nTiempo de ejecución:");
        System.out.println(executionTime + " nanosegundos");

        System.out.println("\nComplejidad temporal esperada:");
        System.out.println("Mejor caso: O(n)");
        System.out.println("Caso promedio: O(n^2)");
        System.out.println("Peor caso: O(n^2)");

        System.out.println("\nComplejidad espacial:");
        System.out.println("O(1) -> algoritmo in-place");

        scanner.close();
    }

    // Función para imprimir arrays
    public static void printArray(int[] array) {

        System.out.print("[ ");

        for (int value : array) {
            System.out.print(value + " ");
        }

        System.out.println("]");
    }
}