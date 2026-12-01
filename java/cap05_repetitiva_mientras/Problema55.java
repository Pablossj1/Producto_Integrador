package cap05_repetitiva_mientras;

/**
 * Problema 55: Dado un número entero en base 10, convertir el número a otra base menor que 10 (Mientras).
 */
import java.util.Scanner;

public class Problema55 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero Base 10: ");
        int n = scanner.nextInt();
        System.out.print("Convertir a base: ");
        int b = scanner.nextInt();
        int i = 0, r = 0;
        while (n > 0) {
            int d = n % b;
            n /= b;
            i = i * 10 + d;
        }
        while (i > 0) {
            int d = i % 10;
            i /= 10;
            r = r * 10 + d;
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
