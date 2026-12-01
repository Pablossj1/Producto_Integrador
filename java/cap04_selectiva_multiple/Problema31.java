package cap04_selectiva_multiple;

/**
 * Problema 31: Dada la nota promedio de un alumno, obtener la categoría.
 */
import java.util.Scanner;

public class Problema31 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Promedio: ");
        int p = scanner.nextInt();
        String c = "";
        if (p >= 0 && p <= 5) {
            c = "PESIMO";
        } else if (p >= 6 && p <= 10) {
            c = "MALO";
        } else if (p >= 11 && p <= 14) {
            c = "REGULAR";
        } else if (p >= 15 && p <= 17) {
            c = "BUENO";
        } else if (p >= 18 && p <= 20) {
            c = "EXCELENTE";
        }
        System.out.println("\nCategoria: " + c);
        scanner.close();
    }
}
