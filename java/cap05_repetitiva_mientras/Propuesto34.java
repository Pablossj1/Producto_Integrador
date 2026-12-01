package cap05_repetitiva_mientras;

/**
 * Propuesto 34: Dado un número entero, determinar cuántos dígitos 0 contiene.
 */
import java.util.Scanner;

public class Propuesto34 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero entero: ");
        long n = scanner.nextLong();
        long temp = Math.abs(n);
        int ceros = 0;
        if (temp == 0) {
            ceros = 1;
        } else {
            while (temp > 0) {
                if (temp % 10 == 0) ceros++;
                temp /= 10;
            }
        }
        System.out.println("\nCantidad de digitos 0: " + ceros);
        scanner.close();
    }
}
