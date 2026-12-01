package cap07_arreglos;

/**
 * Problema 80: Almacene en una matriz de 3x2, 6 números y obtenga la cantidad de pares e impares.
 */
import java.util.Scanner;

public class Problema80 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[3][2];
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        int cp = 0;
        int ci = 0;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                if (n[i][j] % 2 == 0) {
                    cp += 1;
                } else {
                    ci += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cant. Pares: " + cp);
        System.out.println("Cant. Impares: " + ci);
        scanner.close();
    }
}
