package cap07_arreglos;

/**
 * Propuesto 59: Cree una matriz A de 2x2, otra B de 2x2 y obtenga una matriz C = A * B (multiplicación matricial).
 */
import java.util.Scanner;

public class Propuesto59 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] a = new double[2][2];
        double[][] b = new double[2][2];
        double[][] c = new double[2][2];
        System.out.println("Ingrese matriz A (2x2):");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                a[i][j] = scanner.nextDouble();
            }
        }
        System.out.println("Ingrese matriz B (2x2):");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                b[i][j] = scanner.nextDouble();
            }
        }
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                c[i][j] = 0;
                for (int k = 0; k < 2; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("\nMatriz C = A * B:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.printf("%8.2f ", c[i][j]);
            }
            System.out.println();
        }
        scanner.close();
    }
}
