package cap07_arreglos;

/**
 * Problema 79: Ingrese 12 números en un arreglo bidimensional (matriz) de 4x3, y obtenga la suma de cada columna.
 */
import java.util.Scanner;

public class Problema79 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[4][3];
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 2; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        int s0 = 0, s1 = 0, s2 = 0;
        for (int i = 0; i <= 3; i++) {
            s0 += n[i][0];
            s1 += n[i][1];
            s2 += n[i][2];
        }
        System.out.println();
        System.out.println("Suma Col. 0: " + s0);
        System.out.println("Suma Col. 1: " + s1);
        System.out.println("Suma Col. 2: " + s2);
        scanner.close();
    }
}
