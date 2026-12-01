package cap02_secuencial;

/**
 * Propuesto 4: Calcular c y d mediante fórmulas algebraicas
 */
import java.util.Scanner;

public class Propuesto04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de a: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese el valor de b: ");
        double b = sc.nextDouble();
        double denom = Math.pow(a, 2) - Math.pow(b, 2);
        if (denom == 0.0) {
            System.out.println("Error: a^2 - b^2 no puede ser cero.");
        } else {
            double c = (4.0 * Math.pow(a, 4) + 3.0 * b * a + Math.pow(b, 2)) / denom;
            double d = (3.0 * Math.pow(c, 2) + a + b) / 4.0;
            System.out.printf("c = %.4f%n", c);
            System.out.printf("d = %.4f%n", d);
        }
        sc.close();
    }
}
