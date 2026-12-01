package cap06_repetitiva_para;

/**
 * Problema 58: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Para).
 */
import java.util.Scanner;

public class Problema58 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Num. Inicial: ");
        int ni = scanner.nextInt();
        System.out.print("Num. Final: ");
        int nf = scanner.nextInt();
        ni += 1;
        nf -= 1;
        int cp = 0;
        for (int i = ni; i <= nf; i++) {
            if (i % 2 == 0) {
                cp += 1;
            }
        }
        System.out.println("\nCant. Pares: " + cp);
        scanner.close();
    }
}
