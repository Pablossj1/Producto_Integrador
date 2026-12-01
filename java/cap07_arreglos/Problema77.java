package cap07_arreglos;

/**
 * Problema 77: Ordene 4 números usando el método de ordenación por intercambio (burbuja).
 */
import java.util.Scanner;

public class Problema77 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[4];
        for (int i = 0; i <= 3; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        int ls = n.length - 1;
        for (int i = 0; i <= ls - 1; i++) {
            for (int j = 0; j <= ls - 1; j++) {
                if (n[j] > n[j + 1]) {
                    int tmp = n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = tmp;
                }
            }
        }
        System.out.println();
        System.out.println("Ordenado");
        for (int i = 0; i <= 3; i++) {
            System.out.println("Numero " + (i + 1) + ": " + n[i]);
        }
        scanner.close();
    }
}
