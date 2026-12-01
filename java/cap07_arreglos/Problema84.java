package cap07_arreglos;

/**
 * Problema 84: Ingrese 6 números en una matriz de 3x2 y ordene los números de cada columna.
 */
import java.util.Scanner;

public class Problema84 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[3][2];
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        int ls = 2;
        for (int i = 0; i <= ls - 1; i++) {
            for (int j = 0; j <= ls - 1; j++) {
                if (n[j][0] > n[j + 1][0]) {
                    int tmp = n[j][0];
                    n[j][0] = n[j + 1][0];
                    n[j + 1][0] = tmp;
                }
                if (n[j][1] > n[j + 1][1]) {
                    int tmp = n[j][1];
                    n[j][1] = n[j + 1][1];
                    n[j + 1][1] = tmp;
                }
            }
        }
        System.out.println();
        System.out.println("Ordenado por columnas");
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.println("Numero (" + i + "," + j + "): " + n[i][j]);
            }
        }
        scanner.close();
    }
}
