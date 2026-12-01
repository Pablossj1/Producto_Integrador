package cap07_arreglos;

/**
 * Problema 82: Dado la matriz A de 2x2, la matriz B de 2x2; obtenga la suma de dichas matriz.
 */
import java.util.Scanner;

public class Problema82 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] c = new int[2][2];
        System.out.println("Arreglos A:");
        System.out.println("===========");
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                a[i][j] = scanner.nextInt();
            }
        }
        System.out.println();
        System.out.println("Arreglos B:");
        System.out.println("===========");
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                b[i][j] = scanner.nextInt();
            }
        }
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println();
        System.out.println("Arreglos C:");
        System.out.println("===========");
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                System.out.println("Numero (" + i + "," + j + "): " + c[i][j]);
            }
        }
        scanner.close();
    }
}
