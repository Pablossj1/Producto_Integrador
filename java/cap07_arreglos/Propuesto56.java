package cap07_arreglos;

/**
 * Propuesto 56: Ingrese 6 números en una matriz de 3x2 y obtenga la suma de cada fila.
 */
import java.util.Scanner;

public class Propuesto56 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] m = new double[3][2];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Matriz[" + i + "][" + j + "]: ");
                m[i][j] = scanner.nextDouble();
            }
        }
        System.out.println();
        for (int i = 0; i < 3; i++) {
            double sumaFila = 0;
            for (int j = 0; j < 2; j++) {
                sumaFila += m[i][j];
            }
            System.out.printf("Suma fila %d: %.2f%n", i + 1, sumaFila);
        }
        scanner.close();
    }
}
