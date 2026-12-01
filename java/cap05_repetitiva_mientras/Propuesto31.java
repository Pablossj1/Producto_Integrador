package cap05_repetitiva_mientras;

/**
 * Propuesto 31: Obtener el factorial de un número (1 * 2 * ... * N) usando Mientras.
 */
import java.util.Scanner;

public class Propuesto31 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero N: ");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("\nEl factorial no esta definido para numeros negativos.");
        } else {
            long fact = 1;
            int i = 1;
            while (i <= n) {
                fact *= i;
                i++;
            }
            System.out.println("\nFactorial de " + n + ": " + fact);
        }
        scanner.close();
    }
}
