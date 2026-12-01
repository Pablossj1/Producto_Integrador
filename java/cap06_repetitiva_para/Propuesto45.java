package cap06_repetitiva_para;

/**
 * Propuesto 45: Dado un rango de números (a y b), determine cuántos números capicúa hay (usando Para).
 */
import java.util.Scanner;

public class Propuesto45 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese inicio del rango (a): ");
        int a = scanner.nextInt();
        System.out.print("Ingrese fin del rango (b): ");
        int b = scanner.nextInt();
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }
        int cantidad = 0;
        for (int i = a; i <= b; i++) {
            if (i >= 0) {
                int temp = i;
                int inv = 0;
                while (temp > 0) {
                    inv = inv * 10 + (temp % 10);
                    temp /= 10;
                }
                if (inv == i) {
                    cantidad++;
                }
            }
        }
        System.out.println("\nCantidad de numeros capicua: " + cantidad);
        scanner.close();
    }
}
