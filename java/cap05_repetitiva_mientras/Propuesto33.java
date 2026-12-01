package cap05_repetitiva_mientras;

/**
 * Propuesto 33: Calcular la suma y el producto de los N primeros números naturales múltiplos de 3 (3, 6, 9, ..., 3*N).
 */
import java.util.Scanner;

public class Propuesto33 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cantidad N de multiplos de 3: ");
        int n = scanner.nextInt();
        long suma = 0;
        long producto = (n > 0) ? 1 : 0;
        int i = 1;
        while (i <= n) {
            long mult = 3L * i;
            suma += mult;
            producto *= mult;
            i++;
        }
        System.out.println("\nSuma: " + suma);
        System.out.println("Producto: " + producto);
        scanner.close();
    }
}
