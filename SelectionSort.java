/*
 * Selection Sort es un algoritmo de 
 * ordenamiento basado en selección 
 * iterativa del elemento mínimo.
*/
public class SelectionSort {
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        System.out.print("\n--- Array inicial ---\n");
        for (int k : arr) {
            System.out.print(k + " ");
        }
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {52, 18, 43, 21, 89, 37, 60};
        selectionSort(arr);
        System.out.print("\n--- Array final ---\n");
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }
}