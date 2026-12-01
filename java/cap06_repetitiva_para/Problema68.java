package cap06_repetitiva_para;

/**
 * Problema 68: Determine si un número es primo (Para).
 */
import java.util.Scanner;

public class Problema68 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        boolean flag = true;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                flag = false;
                break;
            }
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
