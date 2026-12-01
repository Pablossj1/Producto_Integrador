package cap05_repetitiva_mientras;

/**
 * Problema 47: Dado un número, devolver el dígito mayor (Mientras).
 */
import java.util.Scanner;

public class Problema47 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int m = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > m) {
                m = d;
            }
            n /= 10;
        }
        System.out.println("\nDigito mayor: " + m);
        scanner.close();
    }
}
