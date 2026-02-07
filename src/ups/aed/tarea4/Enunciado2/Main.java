package ups.aed.tarea4.Enunciado2;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        int n = 100000; // tamaño del arreglo
        int[] arreglo = new Random().ints(n, -1000, 1000).toArray();
        int target = 100;

        // Solución genérica
        long inicio = System.nanoTime();
        boolean resultadoBruto = ProblemaComplejidad.sumaDosNumerosBruto(arreglo, target);
        long fin = System.nanoTime();
        System.out.println("Solución genérica: " + resultadoBruto);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");

        // Solución optimizada
        inicio = System.nanoTime();
        boolean resultadoOpt = ProblemaComplejidad.sumaDosNumerosOptimizada(arreglo, target);
        fin = System.nanoTime();
        System.out.println("Solución optimizada: " + resultadoOpt);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");
    }
}

