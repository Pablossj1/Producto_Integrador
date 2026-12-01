package cap06_repetitiva_para;

/**
 * Problema 69: Determine cuántos números primos hay en los primeros N números enteros positivos.
 */
import java.util.Scanner;

public class Problema69 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = 0;
        for (int i = 2; i <= n; i++) {
            boolean flag = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                c += 1;
            }
        }
        System.out.println("\nCantidad: " + c);
        scanner.close();
    }
}
