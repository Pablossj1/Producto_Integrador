package cap07_arreglos;

/**
 * Problema 75: Busque un número en 7 números ingresados; determine la posición y si existe o no el número buscado. Use el método de búsqueda secuencial.
 */
import java.util.Scanner;

public class Problema75 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[7];
        for (int i = 0; i <= 6; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        System.out.print("Numero a buscar: ");
        int nb = scanner.nextInt();
        String r = "NO EXISTE";
        int p = -1;
        for (int i = 0; i <= 6; i++) {
            if (n[i] == nb) {
                r = "EXISTE";
                p = i;
                break;
            }
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
        System.out.println("Posicion: " + p);
        scanner.close();
    }
}
