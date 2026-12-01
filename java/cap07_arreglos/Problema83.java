package cap07_arreglos;

/**
 * Problema 83: Ingrese 6 números en una matriz de 3x2 y obtenga el numero mayor ingresado.
 */
import java.util.Scanner;

public class Problema83 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[3][2];
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        int m = n[0][0];
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                if (n[i][j] > m) {
                    m = n[i][j];
                }
            }
        }
        System.out.println();
        System.out.println("Mayor: " + m);
        scanner.close();
    }
}
