package cap05_repetitiva_mientras;

/**
 * Propuesto 38: Dado un rango de números (a y b), determine cuántos números capicúa hay.
 */
import java.util.Scanner;

public class Propuesto38 {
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
            if (num >= 0) {
                int temp = num;
                int inv = 0;
                while (temp > 0) {
                    inv = inv * 10 + (temp % 10);
                    temp /= 10;
                }
                if (inv == num) cantidad++;
            }
            num++;
        }

        System.out.println("\nCantidad de numeros capicua en [" + a + ", " + b + "]: " + cantidad);
        scanner.close();
    }
}
