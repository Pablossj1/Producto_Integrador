package cap06_repetitiva_para;

/**
 * Problema 61: Hallar el cuadrado de un número usando relación N^2 = 1 + 3 + 5 + ... + (2N-1).
 */
import java.util.Scanner;

public class Problema61 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = 0;
        for (int i = 1; i <= n; i++) {
            c += (2 * i - 1);
        }
        System.out.println("\nCuadrado: " + c);
        scanner.close();
    }
}
