package cap07_arreglos;

/**
 * Propuesto 53: Dados 6 números, almacénelos en un vector, luego obtenga cuántos números múltiplos de n ha ingresado.
 */
import java.util.Scanner;

public class Propuesto53 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] v = new int[6];
        for (int i = 0; i < 6; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            v[i] = scanner.nextInt();
        }
        System.out.print("Ingrese el divisor (n): ");
        int n = scanner.nextInt();
        int cantidad = 0;
        if (n != 0) {
            for (int i = 0; i < 6; i++) {
                if (v[i] % n == 0) {
                    cantidad++;
                }
            }
        }
        System.out.println("\nCantidad de multiplos de " + n + ": " + cantidad);
        scanner.close();
    }
}
