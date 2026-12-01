package cap02_secuencial;

/**
 * Problema 9: Crear un programa para encontrar el área de un círculo.
 */
import java.util.Scanner;

public class Problema09 {
    public static void main(String[] args) {
        final double PI = 3.14159;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Radio: ");
        double r = scanner.nextDouble();
        double a = PI * Math.pow(r, 2);
        System.out.println("\nArea: " + a);
        scanner.close();
    }
}
