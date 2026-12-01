package cap07_arreglos;

/**
 * Problema 72: Dados 5 números, obtener el número mayor.
 */
import java.util.Scanner;

public class Problema72 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[5];
        for (int i = 0; i <= 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        int m = n[0];
        for (int i = 0; i <= 4; i++) {
            if (n[i] > m) {
                m = n[i];
            }
        }
        System.out.println();
        System.out.println("Mayor: " + m);
        scanner.close();
    }
}
