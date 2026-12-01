package cap07_arreglos;

/**
 * Propuesto 58: En una matriz de 2x3 ingrese 6 números, multiplique su contenido por un valor K y obtenga la suma de la matriz resultante.
 */
import java.util.Scanner;

public class Propuesto58 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] m = new double[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Matriz[" + i + "][" + j + "]: ");
                m[i][j] = scanner.nextDouble();
            }
        }
        System.out.print("Valor K: ");
        double k = scanner.nextDouble();
        double suma = 0;
        System.out.println("\nMatriz resultante:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                m[i][j] *= k;
                suma += m[i][j];
                System.out.printf("%8.2f ", m[i][j]);
            }
            System.out.println();
        }
        System.out.printf("%nSuma de la matriz resultante: %.2f%n", suma);
        scanner.close();
    }
}
