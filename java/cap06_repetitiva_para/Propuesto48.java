package cap06_repetitiva_para;

/**
 * Propuesto 48: Calcule de cuántas formas se pueden ordenar n objetos (permutaciones = n!).
 */
import java.util.Scanner;

public class Propuesto48 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cantidad de objetos (n): ");
        int n = scanner.nextInt();
        long perm = 1;
        for (int i = 1; i <= n; i++) {
            perm *= i;
        }
        System.out.println("\nFormas de ordenar " + n + " objetos (" + n + "!): " + perm);
        scanner.close();
    }
}
