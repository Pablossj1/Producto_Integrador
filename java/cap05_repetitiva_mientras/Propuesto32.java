package cap05_repetitiva_mientras;

/**
 * Propuesto 32: Dado un rango de números enteros (a y b), obtener la cantidad de números pares e impares que contiene el rango, sin considerar los múltiplos de 5.
 */
import java.util.Scanner;

public class Propuesto32 {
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

        int pares = 0, impares = 0;
        int i = a;
        while (i <= b) {
            if (i % 5 != 0) {
                if (i % 2 == 0) pares++;
                else impares++;
            }
            i++;
        }

        System.out.println("\nCantidad de pares (sin multiplos de 5): " + pares);
        System.out.println("Cantidad de impares (sin multiplos de 5): " + impares);
        scanner.close();
    }
}
