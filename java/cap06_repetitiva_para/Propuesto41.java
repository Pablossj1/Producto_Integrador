package cap06_repetitiva_para;

/**
 * Propuesto 41: Calcule la suma de los cuadrados y cubos de los N primeros números naturales (1..N).
 */
import java.util.Scanner;

public class Propuesto41 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese N: ");
        int n = scanner.nextInt();
        long sumaCuadrados = 0;
        long sumaCubos = 0;
        for (int i = 1; i <= n; i++) {
            sumaCuadrados += (long) i * i;
            sumaCubos += (long) i * i * i;
        }
        System.out.println("\nSuma de cuadrados: " + sumaCuadrados);
        System.out.println("Suma de cubos: " + sumaCubos);
        scanner.close();
    }
}
