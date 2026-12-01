package cap02_secuencial;

/**
 * Propuesto 10: Convertir grados sexagesimales a centesimales
 */
import java.util.Scanner;

public class Propuesto10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese los grados sexagesimales: ");
        double s = sc.nextDouble();
        double c = s * 10.0 / 9.0;
        System.out.printf("Grados centesimales: %.4f%n", c);
        sc.close();
    }
}
