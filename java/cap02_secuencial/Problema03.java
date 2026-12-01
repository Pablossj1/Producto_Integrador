package cap02_secuencial;

/**
 * Problema 3: Dado el valor de venta de un producto, hallar el IGV (19 %) y el precio de venta.
 */
import java.util.Scanner;

public class Problema03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor de venta: ");
        double vv = scanner.nextDouble();
        double igv = vv * 0.19;
        double pv = vv + igv;
        System.out.println("\nIGV: " + igv);
        System.out.println("precio de venta: " + pv);
        scanner.close();
    }
}
