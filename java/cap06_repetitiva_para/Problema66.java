package cap06_repetitiva_para;

/**
 * Problema 66: Hallar cuántos múltiplos de M hay en un rango de números enteros.
 */
import java.util.Scanner;

public class Problema66 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Num. Inicial: ");
        int ni = scanner.nextInt();
        System.out.print("Num. Final: ");
        int nf = scanner.nextInt();
        System.out.print("Num. Multiplo: ");
        int nm = scanner.nextInt();
        int c = 0;
        for (int i = ni; i <= nf; i++) {
            if (i % nm == 0) {
                c += 1;
            }
        }
        System.out.println("\nCantidad: " + c);
        scanner.close();
    }
}
