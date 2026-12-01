package cap05_repetitiva_mientras;

/**
 * Problema 45: Dado un número, determinar cuántos dígitos tiene (Mientras).
 */
import java.util.Scanner;

public class Problema45 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = 0;
        while (n > 0) {
            n = n / 10;
            c += 1;
        }
        System.out.println("\nCant. Digitos: " + c);
        scanner.close();
    }
}
