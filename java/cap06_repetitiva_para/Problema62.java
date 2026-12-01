package cap06_repetitiva_para;

/**
 * Problema 62: Indicar si un número es perfecto o no (Para).
 */
import java.util.Scanner;

public class Problema62 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int s = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                s += i;
            }
        }
        String r;
        if (n == s) {
            r = "PERFECTO";
        } else {
            r = "NO ES PERFECTO";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
