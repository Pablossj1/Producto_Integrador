package cap06_repetitiva_para;

/**
 * Propuesto 46: Dada la cantidad de cifras y un divisor, determine cuántos números múltiplos existen del divisor con dichas cifras.
 */
import java.util.Scanner;

public class Propuesto46 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cantidad de cifras: ");
        int cifras = scanner.nextInt();
        System.out.print("Divisor: ");
        int divisor = scanner.nextInt();
        long cantidad = 0;
        if (cifras >= 1 && divisor != 0) {
            long inicio = (long) Math.pow(10, cifras - 1);
            long fin = (long) Math.pow(10, cifras) - 1;
            for (long i = inicio; i <= fin; i++) {
                if (i % divisor == 0) {
                    cantidad++;
                }
            }
        }
        System.out.println("\nCantidad de multiplos de " + divisor + " con " + cifras + " cifras: " + cantidad);
        scanner.close();
    }
}
