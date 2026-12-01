package cap05_repetitiva_mientras;

/**
 * Problema 46: Dado un número, determinar la cantidad de dígitos pares que contiene (Mientras).
 */
import java.util.Scanner;

public class Problema46 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = 0;
        while (n > 0) {
            int d = n % 10;
            if (d % 2 == 0) {
                c += 1;
            }
            n /= 10;
        }
        System.out.println("\nCant. Digito pares: " + c);
        scanner.close();
    }
}
