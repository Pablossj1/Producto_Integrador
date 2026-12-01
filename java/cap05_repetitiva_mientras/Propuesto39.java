package cap05_repetitiva_mientras;

/**
 * Propuesto 39: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de Euclides (divisiones sucesivas).
 */
import java.util.Scanner;

public class Propuesto39 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Primer numero: ");
        int a = scanner.nextInt();
        System.out.print("Segundo numero: ");
        int b = scanner.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }

        System.out.println("\nMCD (Euclides): " + x);
        scanner.close();
    }
}
