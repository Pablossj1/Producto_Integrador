package cap03_selectiva_simple_doble;

/**
 * Problema 24: Elabore un algoritmo que obtenga las raíces reales de una ecuación de segundo grado.
 */
import java.util.Scanner;

public class Problema24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("a: ");
        double a = scanner.nextDouble();
        System.out.print("b: ");
        double b = scanner.nextDouble();
        System.out.print("c: ");
        double c = scanner.nextDouble();

        double d = Math.pow(b, 2.0) - 4.0 * a * c;
        double x1, x2;
        if (a != 0 && d >= 0) {
            x1 = (-b + Math.sqrt(d)) / (2 * a);
            x2 = (-b - Math.sqrt(d)) / (2 * a);
        } else {
            x1 = 0;
            x2 = 0;
        }
        System.out.println("\nx1: " + x1);
        System.out.println("x2: " + x2);
        scanner.close();
    }
}
