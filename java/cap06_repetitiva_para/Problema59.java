package cap06_repetitiva_para;

/**
 * Problema 59: Obtener la cantidad de los primeros N números múltiplos de 5 (Para).
 */
import java.util.Scanner;

public class Problema59 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = 0;
        for (int i = 1; i <= n; i += 5) {
            c += 1;
        }
        System.out.println("\nCantidad: " + c);
        scanner.close();
    }
}
