package ups.aed.tarea4.Enunciado1;

	public class Main {
		public static void main(String[] args) {
	        AlgoritmosMatriz am = new AlgoritmosMatriz(1000, 1000);

	        int x = 50;
	        System.out.println("Secuencial: " + am.busquedaSecuencial(x));
	        System.out.println("Binaria: " + am.busquedaBinaria(x));
	        System.out.println("Interpolación: " + am.busquedaInterpolacion(x));
	        System.out.println("---------------------------------------------------");

	        am.bubbleSort();
	        am.insertionSort();
	        am.mergeSort();
	        am.shellSort();
	        am.countingSort();
	        am.radixSort();
	    }
	}