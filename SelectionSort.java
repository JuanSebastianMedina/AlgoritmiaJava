/*
 * Selection Sort es un algoritmo de 
 * ordenamiento basado en selección 
 * iterativa del elemento mínimo.
*/
public class SelectionSort {
    public static void selectionSort(int[] arr) {
        // cuenta la cantidad del array
        int n = arr.length;
        int contador = 0;
        int swapp = 0;
        // muestra el array original
        System.out.print("\n--- Array inicial ---\n");
        for (int k : arr) {
            System.out.print(k + " ");
        }
        // ciclo externo, pasa por cada espacio
        for (int i = 0; i < n - 1; i++) {
            System.out.print("\n--- Ciclo externo " + i + " ---\n");
            for (int k : arr){
                System.out.print(k + " ");
            }
            // pasa el indice a la variable min
            int minIndex = i;
            // ciclo interno, aumenta el indice
            for (int j = i + 1; j < n; j++) {
                // si j (i+1) < i (min) -> i (min) = j (i+1)
                if (arr[j] < arr[minIndex]) {
                    contador += 1;
                    swapp += 1;
                    System.out.print("\n " + arr[j] + " < " + arr[minIndex] + " / cont " + contador + " swapp " + swapp);
                    minIndex = j;
                }
                else {
                    contador += 1;
                    System.out.print("\n " + arr[j] + " > " + arr[minIndex] + " / cont " + contador + " swapp " + swapp);
                }
            }
            // ejecuta el intercambio
            // temporal = min
            int temp = arr[minIndex];
            // min = i
            arr[minIndex] = arr[i];
            // i = temporal
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        // define array
        int[] arr = {52, 18, 43, 21, 89, 37, 60};
        // envia el array
        selectionSort(arr);
        // muestra el array final
        System.out.print("\n--- Array final ---\n");
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }
}