package ups.aed.tarea4.Enunciado2;
import java.util.*;

public class ProblemaComplejidad {
    
    // Solución genérica O(n^2)
    public static boolean sumaDosNumerosBruto(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                	System.out.println("Par encontrado (Bruto): " + arr[i] + " + " + arr[j] + " = " + target);
                    return true;
                }
            }
        }
        return false;
    }

    // Solución optimizada O(n)
    public static boolean sumaDosNumerosOptimizada(int[] arr, int target) {
        Set<Integer> vistos = new HashSet<>();
        for (int num : arr) {
            if (vistos.contains(target - num)) {
            	System.out.println("Par encontrado (Optimizada): " + num + " + " + (target - num) + " = " + target);
                return true;
            }
            vistos.add(num);
        }
        return false;
    }
}
