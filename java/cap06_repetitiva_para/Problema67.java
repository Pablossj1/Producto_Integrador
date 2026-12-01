package cap06_repetitiva_para;

/**
 * Problema 67: Crear un algoritmo para hallar el factorial de un número (Para).
 */
import java.util.Scanner;

public class Problema67 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        System.out.println("\nFactorial: " + f);
        scanner.close();
    }
}
