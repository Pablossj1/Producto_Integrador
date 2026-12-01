package cap05_repetitiva_mientras;

/**
 * Propuesto 37: Dado un rango de números (a y b), determine cuántos números primos contiene.
 */
import java.util.Scanner;

public class Propuesto37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Inicio del rango (a): ");
        int a = scanner.nextInt();
        System.out.print("Fin del rango (b): ");
        int b = scanner.nextInt();
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        int cantidad = 0;
        int num = a;
        while (num <= b) {
            if (num >= 2) {
                boolean esPrimo = true;
                int d = 2;
                while (d * d <= num && esPrimo) {
                    if (num % d == 0) {
                        esPrimo = false;
                    }
                    d++;
                }
                if (esPrimo) cantidad++;
            }
            num++;
        }

        System.out.println("\nCantidad de numeros primos en [" + a + ", " + b + "]: " + cantidad);
        scanner.close();
    }
}
