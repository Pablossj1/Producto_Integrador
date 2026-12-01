package cap02_secuencial;

/**
 * Problema 5: Hallar la radicación de la raíz n-ésima de a, donde a y n pertenecen a Z+.
 */
import java.util.Scanner;

public class Problema05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("a: ");
        double a = scanner.nextDouble();
        System.out.print("n: ");
        double n = scanner.nextDouble();
        double r = Math.pow(a, 1.0 / n);
        System.out.println("\nRadicacion: " + r);
        scanner.close();
    }
}
