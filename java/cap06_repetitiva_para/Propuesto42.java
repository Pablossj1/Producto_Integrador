package cap06_repetitiva_para;

/**
 * Propuesto 42: Obtener la suma y la cantidad de los números divisibles por 3 y 5 a la vez, de los N primeros números naturales.
 */
import java.util.Scanner;

public class Propuesto42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese N: ");
        int n = scanner.nextInt();
        long suma = 0;
        int cantidad = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                suma += i;
                cantidad++;
            }
        }
        System.out.println("\nCantidad de divisibles por 3 y 5: " + cantidad);
        System.out.println("Suma de divisibles por 3 y 5: " + suma);
        scanner.close();
    }
}
