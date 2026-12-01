package cap09_subalgoritmos;

/**
 * Propuesto 80: Multiplicación de dos matrices 2x2 usando una función
 */
import java.util.Scanner;

public class Propuesto80 {
    public static double[][] multiplicarMatrices(double[][] a, double[][] b) {
        double[][] c = new double[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                c[i][j] = a[i][0] * b[0][j] + a[i][1] * b[1][j];
            }
        }
        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] a = new double[2][2];
        double[][] b = new double[2][2];

        System.out.println("Ingrese los elementos de la matriz A (2x2):");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                a[i][j] = sc.nextDouble();
            }
        }

        System.out.println("Ingrese los elementos de la matriz B (2x2):");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                b[i][j] = sc.nextDouble();
            }
        }

        double[][] c = multiplicarMatrices(a, b);
        System.out.println("Matriz resultante C = A * B:");
        for (int i = 0; i < 2; i++) {
            System.out.printf("%.2f\t%.2f%n", c[i][0], c[i][1]);
        }
        sc.close();
    }
}
