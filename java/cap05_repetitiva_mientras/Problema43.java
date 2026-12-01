package cap05_repetitiva_mientras;

/**
 * Problema 43: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Mientras).
 */
import java.util.Scanner;

public class Problema43 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Num. Inicial: ");
        int ni = scanner.nextInt();
        System.out.print("Num. Final: ");
        int nf = scanner.nextInt();
        int cp = 0;
        int i = ni + 1;
        while (i < nf) {
            if (i % 2 == 0) {
                cp += 1;
            }
            i++;
        }
        System.out.println("\nCant. Pares: " + cp);
        scanner.close();
    }
}
