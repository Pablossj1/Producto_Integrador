package cap02_secuencial;

/**
 * Problema 7: Determinar la suma de los N primeros números enteros positivos.
 */
import java.util.Scanner;

public class Problema07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int s = (n * (n + 1)) / 2;
        System.out.println("\nSuma: " + s);
        scanner.close();
    }
}
