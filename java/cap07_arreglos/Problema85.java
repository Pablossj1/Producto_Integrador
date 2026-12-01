package cap07_arreglos;

/**
 * Problema 85: Almacene 9 números en una matriz de 3x3 y obtenga los números ordenados.
 */
import java.util.Scanner;

public class Problema85 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[3][3];
        int[] o = new int[9];
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        int x = 0;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                o[x] = n[i][j];
                x++;
            }
        }
        int ls = o.length - 1;
        for (int i = 0; i <= ls - 1; i++) {
            for (int j = 0; j <= ls - 1; j++) {
                if (o[j] > o[j + 1]) {
                    int tmp = o[j + 1];
                    o[j + 1] = o[j];
                    o[j] = tmp;
                }
            }
        }
        x = 0;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                n[i][j] = o[x];
                x++;
            }
        }
        System.out.println();
        System.out.println("Ordenado");
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                System.out.println("Numero (" + i + "," + j + "): " + n[i][j]);
            }
        }
        scanner.close();
    }
}
