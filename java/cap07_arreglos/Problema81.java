package cap07_arreglos;

/**
 * Problema 81: Busque un número dentro de una matriz de 4x3, determine la posición y si existe o no el número buscado, use el método de búsqueda secuencial.
 */
import java.util.Scanner;

public class Problema81 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] n = new int[4][3];
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 2; j++) {
                System.out.print("Numero (" + i + "," + j + "): ");
                n[i][j] = scanner.nextInt();
            }
        }
        System.out.print("Numero a buscar: ");
        int nb = scanner.nextInt();
        String r = "NO EXISTE";
        int p1 = -1;
        int p2 = -1;
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 2; j++) {
                if (n[i][j] == nb) {
                    r = "SI EXISTE";
                    p1 = i;
                    p2 = j;
                    break;
                }
            }
            if (r.equals("SI EXISTE")) {
                break;
            }
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
        System.out.println("Posicion 1era Dim.: " + p1);
        System.out.println("Posicion 2da Dim.: " + p2);
        scanner.close();
    }
}
