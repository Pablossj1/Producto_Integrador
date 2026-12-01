package cap06_repetitiva_para;

/**
 * Problema 60: Obtener la suma de pares e impares de los primeros N números enteros positivos (Para).
 */
import java.util.Scanner;

public class Problema60 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int sp = 0, si = 0;
        for (int i = 1; i <= n; i += 2) {
            si += i;
        }
        for (int i = 2; i <= n; i += 2) {
            sp += i;
        }
        System.out.println("\nSuma pares: " + sp);
        System.out.println("Suma impares: " + si);
        scanner.close();
    }
}
