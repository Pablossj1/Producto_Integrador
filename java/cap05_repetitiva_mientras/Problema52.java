package cap05_repetitiva_mientras;

/**
 * Problema 52: Determine si un número es capicúa o no (Mientras).
 */
import java.util.Scanner;

public class Problema52 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int t = n, i = 0;
        while (t > 0) {
            int d = t % 10;
            t /= 10;
            i = i * 10 + d;
        }
        String r;
        if (n == i) {
            r = "ES CAPICUA";
        } else {
            r = "NO ES CAPICUA";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
