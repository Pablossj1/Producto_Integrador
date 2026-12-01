package cap07_arreglos;

/**
 * Propuesto 55: Ingrese 6 números en un vector y determine cuántos números repetidos existen.
 */
import java.util.Scanner;

public class Propuesto55 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] v = new int[6];
        boolean[] contado = new boolean[6];
        for (int i = 0; i < 6; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            v[i] = scanner.nextInt();
        }
        int valoresDistintosRepetidos = 0;
        int totalRepeticiones = 0;
        for (int i = 0; i < 6; i++) {
            if (!contado[i]) {
                int ocurrencias = 1;
                for (int j = i + 1; j < 6; j++) {
                    if (v[j] == v[i]) {
                        ocurrencias++;
                        contado[j] = true;
                    }
                }
                if (ocurrencias > 1) {
                    valoresDistintosRepetidos++;
                    totalRepeticiones += (ocurrencias - 1);
                }
            }
        }
        System.out.println("\nCantidad de valores distintos que se repiten: " + valoresDistintosRepetidos);
        System.out.println("Total de repeticiones excedentes: " + totalRepeticiones);
        scanner.close();
    }
}
