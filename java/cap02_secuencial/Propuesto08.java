package cap02_secuencial;

/**
 * Propuesto 8: Convertir grados Fahrenheit a Celsius y Kelvin
 */
import java.util.Scanner;

public class Propuesto08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la temperatura en grados Fahrenheit: ");
        double f = sc.nextDouble();
        double c = (f - 32.0) * 5.0 / 9.0;
        double k = c + 273.15;
        System.out.printf("Celsius: %.2f °C%n", c);
        System.out.printf("Kelvin: %.2f K%n", k);
        sc.close();
    }
}
