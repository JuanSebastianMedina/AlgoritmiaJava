/* 
 * algoritmo de ordenamiento que:
 * Recorre repetidamente una lista
 * Compara elementos adyacentes
 * Los intercambia si están en el orden incorrecto
 * En cada iteración, el elemento más grande "flota" hacia el final de la lista, 
 * como una burbuja que sube en el agua.
*/
// algoritmo Bubble sort (ordenamiento burbuja)
public class BubbleSort {
    // clase de ordenamiento, recibe el array
    public static void bubbleSort(int[] arr) {
        // la cantidad de elementos del array
        int n = arr.length;
        // para indice hasta numero del array menos 1 suma 1
        // pasa por cada elemento, 
        for (int i = 0; i < n - 1; i++) {
            System.out.print("\n---Ciclo externo " + i + " = ---\n");
            // ciclo que muestra el estado del array
            for (int k = 0; k < n; k++){
                System.out.print(arr[k] + " ");
            }
            // para indice 2
            // realiza las comparaciones
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    System.out.print("\n   " + arr[j] + " >  " + arr[j+1] + " (swap)");
                    // variable temporal, guarda al mayor
                    int temp = arr[j];
                    // variable del mayor, recibe al menor
                    arr[j] = arr[j + 1];
                    // variable del menor, recibe al mayor
                    arr[j + 1] = temp;
                }
                else {
                    System.out.print("\n   " + arr[j] + " <= " + arr[j+1]);
                }
            }
        }
    }
    // clase principal
    public static void main(String[] args) {
        // define el array
        int[] arr = {52, 18, 43, 21, 89, 37, 60};
        int n = arr.length;
        // muestra array original
        System.out.print("Original: ");
        for (int k = 0; k < n ; k++){
            System.out.print(arr[k] + " ");
        };
        // envia la array como parametro a la otra clase
        bubbleSort(arr);
        // imprime la array ordenada
        System.out.print("\nOrdenado: ");
        // for(int i=0;i<arr.length;i++)
        for (int num : arr) {
            System.out.print( num + " ");
        }
    }
}