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
        // optimiza el ordenamiento
        // optimizado = 18 - 24 (sin restar 1) comparaciones
        // sin optimizar = 21 - 36 (sin restar 1) comparaciones
        boolean swapped;
        // contador de comparaciones
        int contador = 0;
        // contador de cambios
        int swapp = 0;
        // para indice hasta numero del array menos 1 suma 1
        // pasa por cada elemento, 
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            System.out.print("\n---Ciclo externo " + i + " = ---\n");
            // ciclo que muestra el array actualizado
            for (int k : arr){
                System.out.print(k + " ");
            }
            // para indice 2
            // ciclo que realiza las comparaciones adyacentes
            // evita revisar elementos ordenados
            for (int j = 0; j < n -i -1 ; j++) {
                //for (int j = 0; j < n -i -1 ; j++) {
                // si el anterior es mayor entonces cambian de lugar
                if (arr[j] > arr[j + 1]) {
                    System.out.print("\n   " + arr[j] + " >  " + arr[j+1] + " (swap)");
                    // variable temporal, guarda al mayor
                    int temp = arr[j];
                    // variable del mayor, recibe al menor
                    arr[j] = arr[j + 1];
                    // variable del menor, recibe al mayor
                    arr[j + 1] = temp;
                    // guarda que hubo ordenacion
                    swapped = true;
                    contador += 1;
                    swapp += 1;
                }
                else {
                    System.out.print("\n   " + arr[j] + " <= " + arr[j+1]);
                    contador += 1;
                }
                System.out.print(" Comp = " + contador);
                System.out.print(" Camb = " + swapp);
                
            }
            // si no hubo ordenacion en el ciclo interno rompe el ciclo externo
            if (!swapped){
                break;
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
        // for(int i=0; i<arr.length; i++)
        for (int num : arr) {
            System.out.print( num + " ");
        }
    }
}