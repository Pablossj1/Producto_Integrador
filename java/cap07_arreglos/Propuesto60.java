package cap07_arreglos;

/**
 * Propuesto 60: Cree una matriz de 4x3 y obtenga los números mayores de cada columna.
 */
import java.util.Scanner;

public class Propuesto60 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] m = new double[4][3];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Matriz[" + i + "][" + j + "]: ");
                m[i][j] = scanner.nextDouble();
            }
        }
        System.out.println();
        for (int j = 0; j < 3; j++) {
            double mayor = m[0][j];
            for (int i = 1; i < 4; i++) {
                if (m[i][j] > mayor) {
                    mayor = m[i][j];
                }
            }
            System.out.println("Mayor de columna " + (j + 1) + ": " + mayor);
        }
        scanner.close();
    }
}
