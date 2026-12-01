package cap06_repetitiva_para;

/**
 * Problema 64: Calcular suma de la serie s = 1/2 + 2/3 + 3/4 + ... + (n-1)/n.
 */
import java.util.Scanner;

public class Problema64 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        float s = 0;
        for (int i = 1; i <= n - 1; i++) {
            s += (float) i / (i + 1);
        }
        System.out.println("\nSuma: " + s);
        scanner.close();
    }
}
