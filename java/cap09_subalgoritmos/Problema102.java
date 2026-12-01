package cap09_subalgoritmos;

/**
 * Problema 102: Ordene 4 números usando el método de ordenación por intercambio (burbuja). Cree un procedimiento para resolver el problema.
 */
import java.util.Scanner;

public class Problema102 {
    public static void ordenar(int[] n) {
        int ls = 3;
        for (int i = 0; i <= ls - 1; i++) {
            for (int j = 0; j <= ls - 1; j++) {
                if (n[j] > n[j + 1]) {
                    int tmp = n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = tmp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[4];
        for (int i = 0; i <= 3; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        ordenar(n);
        System.out.println();
        System.out.println("Ordenado");
        for (int i = 0; i <= 3; i++) {
            System.out.println("Numero " + (i + 1) + ": " + n[i]);
        }
        scanner.close();
    }
}
