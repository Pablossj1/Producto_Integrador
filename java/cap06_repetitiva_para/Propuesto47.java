package cap06_repetitiva_para;

/**
 * Propuesto 47: Calcule la suma de la serie: s = 1/0! + x/1! + x^2/2! + ... + x^n/n! (ingresar x y n).
 */
import java.util.Scanner;

public class Propuesto47 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese x: ");
        double x = scanner.nextDouble();
        System.out.print("Ingrese n: ");
        int n = scanner.nextInt();
        double s = 1.0;
        double pot = 1.0;
        double fact = 1.0;
        for (int i = 1; i <= n; i++) {
            pot *= x;
            fact *= i;
            s += pot / fact;
        }
        System.out.printf("%nSuma de la serie (s): %.6f%n", s);
        scanner.close();
    }
}
