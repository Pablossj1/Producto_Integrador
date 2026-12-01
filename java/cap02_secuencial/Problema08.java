package cap02_secuencial;

/**
 * Problema 8: Calcular el interés compuesto generado por un capital depositado.
 */
import java.util.Scanner;

public class Problema08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Capital: ");
        double c = scanner.nextDouble();
        System.out.print("Tasa de interes: ");
        double r = scanner.nextDouble();
        System.out.print("Tiempo: ");
        double t = scanner.nextDouble();
        double m = Math.pow(1.0 + r / 100.0, t) * c;
        double i = m - c;
        System.out.println("\nInteres: " + i);
        System.out.println("Monto: " + m);
        scanner.close();
    }
}
