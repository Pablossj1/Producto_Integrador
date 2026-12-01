package cap07_arreglos;

/**
 * Problema 78: Ingrese 6 números en un arreglo de dos dimensiones (matriz) de 3x2 y obtenga la suma de los números ingresados.
 */
import java.util.Scanner;

public class Problema78 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[3][2];
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        int s = 0;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 1; j++) {
                s += n[i][j];
            }
        }
        System.out.println();
        System.out.println("Suma: " + s);
        scanner.close();
    }
}
