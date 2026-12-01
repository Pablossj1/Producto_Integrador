package cap06_repetitiva_para;

/**
 * Problema 56: Obtener la suma de los primeros N números naturales positivos (Para).
 */
import java.util.Scanner;

public class Problema56 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int s = 0;
        for (int i = 1; i <= n; i++) {
            s += i;
        }
        System.out.println("\nSuma: " + s);
        scanner.close();
    }
}
