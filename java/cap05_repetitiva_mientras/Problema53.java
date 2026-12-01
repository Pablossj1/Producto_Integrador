package cap05_repetitiva_mientras;

/**
 * Problema 53: Dado un número, determine si se trata de un número primo (Mientras).
 */
import java.util.Scanner;

public class Problema53 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        boolean flag = true;
        int i = 2;
        while (i <= n / 2) {
            if (n % i == 0) {
                flag = false;
                break;
            }
            i++;
        }
        String r;
        if (flag && n > 1) {
            r = "ES PRIMO";
        } else {
            r = "NO ES PRIMO";
        }
        System.out.println("\nRespuesta: " + r);
        scanner.close();
    }
}
