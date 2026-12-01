package cap05_repetitiva_mientras;

/**
 * Problema 50: Indicar si un número es cubo perfecto (Armstrong) o no (Mientras).
 */
import java.util.Scanner;

public class Problema50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int t = n, s = 0;
        while (t > 0) {
            int d = t % 10;
            t /= 10;
            s += (int) Math.pow(d, 3.0);
        }
        String r;
        if (n == s) {
            r = "CUBO PERFECTO";
        } else {
            r = "NO ES CUBO PERFECTO";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
