package cap06_repetitiva_para;

/**
 * Propuesto 50: Obtenga la cantidad de los números capicúas de n cifras.
 */
import java.util.Scanner;

public class Propuesto50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cantidad de cifras (n): ");
        int n = scanner.nextInt();
        long cantidad = 0;
        if (n >= 1) {
            long inicio = (long) Math.pow(10, n - 1);
            long fin = (long) Math.pow(10, n) - 1;
            for (long num = inicio; num <= fin; num++) {
                long temp = num;
                long inv = 0;
                while (temp > 0) {
                    inv = inv * 10 + (temp % 10);
                    temp /= 10;
                }
                if (inv == num) {
                    cantidad++;
                }
            }
        }
        System.out.println("\nCantidad de numeros capicuas de " + n + " cifras: " + cantidad);
        scanner.close();
    }
}
