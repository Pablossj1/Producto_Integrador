package cap06_repetitiva_para;

/**
 * Propuesto 49: Obtenga la cantidad de los números primos de n cifras.
 */
import java.util.Scanner;

public class Propuesto49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cantidad de cifras (n): ");
        int n = scanner.nextInt();
        long cantidad = 0;
        if (n >= 1) {
            long inicio = (long) Math.pow(10, n - 1);
            long fin = (long) Math.pow(10, n) - 1;
            for (long num = inicio; num <= fin; num++) {
                if (num >= 2) {
                    boolean esPrimo = true;
                    for (long d = 2; d * d <= num; d++) {
                        if (num % d == 0) {
                            esPrimo = false;
                            break;
                        }
                    }
                    if (esPrimo) {
                        cantidad++;
                    }
                }
            }
        }
        System.out.println("\nCantidad de numeros primos de " + n + " cifras: " + cantidad);
        scanner.close();
    }
}
