package cap04_selectiva_multiple;

/**
 * Problema 37: Calificar lanzamiento de tres dados según cantidad de seis obtenidos.
 */
import java.util.Scanner;

public class Problema37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Dado 1: ");
        int d1 = scanner.nextInt();
        System.out.print("Dado 2: ");
        int d2 = scanner.nextInt();
        System.out.print("Dado 3: ");
        int d3 = scanner.nextInt();
        String p;
        if (d1 == 6 && d2 == 6 && d3 == 6) {
            p = "ORO";
        } else if ((d1 == 6 && d2 == 6) || (d1 == 6 && d3 == 6) || (d2 == 6 && d3 == 6)) {
            p = "PLATA";
        } else if (d1 == 6 || d2 == 6 || d3 == 6) {
            p = "BRONCE";
        } else {
            p = "PERDIO";
        }
        System.out.println("\nPremio: " + p);
        scanner.close();
    }
}
