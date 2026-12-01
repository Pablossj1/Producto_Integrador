package cap05_repetitiva_mientras;

/**
 * Problema 49: Dado un número, devuelva el inverso del número (Mientras).
 */
import java.util.Scanner;

public class Problema49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int i = 0;
        while (n > 0) {
            int d = n % 10;
            n = n / 10;
            i = i * 10 + d;
        }
        System.out.println("\nInverso: " + i);
        scanner.close();
    }
}
