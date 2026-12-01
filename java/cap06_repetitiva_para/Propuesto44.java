package cap06_repetitiva_para;

/**
 * Propuesto 44: Calcule la suma y la cantidad de números de la serie de Fibonacci menores a N (empezando con 0 y 1).
 */
import java.util.Scanner;

public class Propuesto44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese N: ");
        long n = scanner.nextLong();
        long suma = 0;
        int cantidad = 0;
        System.out.print("\nSerie:");
        for (long a = 0, b = 1; a < n; ) {
            System.out.print(" " + a);
            suma += a;
            cantidad++;
            long siguiente = a + b;
            a = b;
            b = siguiente;
        }
        System.out.println("\nCantidad: " + cantidad);
        System.out.println("Suma: " + suma);
        scanner.close();
    }
}
