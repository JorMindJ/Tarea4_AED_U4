package ups.aed.tarea4.Enunciado1;

import java.util.*;

public class AlgoritmosMatriz {
    private int[][] matriz;
    private int[] arreglo;

    public AlgoritmosMatriz(int filas, int columnas) {
        matriz = new int[filas][columnas];
        Random rand = new Random();
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = rand.nextInt(2001) - 1000; // entre -1000 y 1000
            }
        }
        arreglo = Arrays.stream(matriz).flatMapToInt(Arrays::stream).toArray();
    }
    // ------------------ BÚSQUEDAS ------------------

    // Búsqueda secuencial
    public boolean busquedaSecuencial(int x) {
        for (int num : arreglo) {
            if (num == x) return true;
        }
        return false;
    }

    // Búsqueda binaria (requiere arreglo ordenado)
    public boolean busquedaBinaria(int x) {
        Arrays.sort(arreglo);
        int inicio = 0, fin = arreglo.length - 1;
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            if (arreglo[medio] == x) return true;
            if (arreglo[medio] < x) inicio = medio + 1;
            else fin = medio - 1;
        }
        return false;
    }

    // Búsqueda por interpolación (requiere ordenado y distribución uniforme)
    public boolean busquedaInterpolacion(int x) {
        Arrays.sort(arreglo);
        int inicio = 0, fin = arreglo.length - 1;
        while (inicio <= fin && x >= arreglo[inicio] && x <= arreglo[fin]) {
            int pos = inicio + (int)((double)(x - arreglo[inicio]) * (fin - inicio) / 
                                     (arreglo[fin] - arreglo[inicio]));
            if (arreglo[pos] == x) return true;
            if (arreglo[pos] < x) inicio = pos + 1;
            else fin = pos - 1;
        }
        return false;
    }
    
    // ------------------ MÉTODO AUXILIAR ------------------
    private void mostrarResultados(String nombre, int[] arr, long tiempo) {
        System.out.println(nombre + " tardó: " + tiempo + " ns");
        System.out.println("Primeros 10 elementos ordenados: " + Arrays.toString(Arrays.copyOf(arr, 10)));
        System.out.println("---------------------------------------------------");
    }

    // ------------------ ORDENACIONES ------------------

    public void bubbleSort() {
        int[] arr = arreglo.clone();
        long inicio = System.nanoTime();
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        long fin = System.nanoTime();
        mostrarResultados("Bubble Sort", arr, fin - inicio);
    }

    public void insertionSort() {
        int[] arr = arreglo.clone();
        long inicio = System.nanoTime();
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        long fin = System.nanoTime();
        mostrarResultados("Insertion Sort", arr, fin - inicio);
    }

    public void mergeSort() {
        int[] arr = arreglo.clone();
        long inicio = System.nanoTime();
        mergeSortRec(arr, 0, arr.length - 1);
        long fin = System.nanoTime();
        mostrarResultados("Merge Sort", arr, fin - inicio);
    }

    private void mergeSortRec(int[] arr, int izq, int der) {
        if (izq < der) {
            int mid = (izq + der) / 2;
            mergeSortRec(arr, izq, mid);
            mergeSortRec(arr, mid+1, der);
            merge(arr, izq, mid, der);
        }
    }

    private void merge(int[] arr, int izq, int mid, int der) {
        int n1 = mid - izq + 1;
        int n2 = der - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        System.arraycopy(arr, izq, L, 0, n1);
        System.arraycopy(arr, mid+1, R, 0, n2);

        int i=0, j=0, k=izq;
        while (i<n1 && j<n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i<n1) arr[k++] = L[i++];
        while (j<n2) arr[k++] = R[j++];
    }

    public void shellSort() {
        int[] arr = arreglo.clone();
        long inicio = System.nanoTime();
        for (int gap = arr.length/2; gap > 0; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j-gap] > temp; j -= gap) {
                    arr[j] = arr[j-gap];
                }
                arr[j] = temp;
            }
        }
        long fin = System.nanoTime();
        mostrarResultados("Shell Sort", arr, fin - inicio);
    }

    public void countingSort() {
        int[] arr = arreglo.clone();
        long inicio = System.nanoTime();
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];

        for (int num : arr) count[num - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i-1];
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
        long fin = System.nanoTime();
        mostrarResultados("Counting Sort", output, fin - inicio);
    }

    public void radixSort() {
        int[] arr = Arrays.stream(arreglo).map(Math::abs).toArray();
        long inicio = System.nanoTime();
        int max = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; max/exp > 0; exp *= 10) {
            countingSortRadix(arr, exp);
        }
        long fin = System.nanoTime();
        mostrarResultados("Radix Sort", arr, fin - inicio);
    }

    private void countingSortRadix(int[] arr, int exp) {
        int[] output = new int[arr.length];
        int[] count = new int[10];
        for (int num : arr) count[(num/exp)%10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i-1];
        for (int i = arr.length-1; i >= 0; i--) {
            output[count[(arr[i]/exp)%10]-1] = arr[i];
            count[(arr[i]/exp)%10]--;
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }
}








