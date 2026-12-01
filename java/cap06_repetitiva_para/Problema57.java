package cap06_repetitiva_para;

/**
 * Problema 57: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Para).
 */
import java.util.Scanner;

public class Problema57 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Num. Inicial: ");
        int ni = scanner.nextInt();
        System.out.print("Num. Final: ");
        int nf = scanner.nextInt();
        ni += 1;
        nf -= 1;
        int c = 0;
        for (int i = ni; i <= nf; i++) {
            c += 1;
        }
        System.out.println("\nCantidad: " + c);
        scanner.close();
    }
}
