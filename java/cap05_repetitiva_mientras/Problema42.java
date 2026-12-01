package cap05_repetitiva_mientras;

/**
 * Problema 42: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Mientras).
 */
import java.util.Scanner;

public class Problema42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Num. Inicial: ");
        int ni = scanner.nextInt();
        System.out.print("Num. Final: ");
        int nf = scanner.nextInt();
        int c = 0;
        int i = ni + 1;
        while (i < nf) {
            c += 1;
            i++;
        }
        System.out.println("\nCantidad: " + c);
        scanner.close();
    }
}
