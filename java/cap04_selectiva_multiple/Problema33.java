package cap04_selectiva_multiple;

/**
 * Problema 33: Determinar facultad según puntaje de ingreso.
 */
import java.util.Scanner;

public class Problema33 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Puntaje: ");
        int p = scanner.nextInt();
        String f = "";
        if (p >= 70 && p <= 79)
            f = "CIENCIAS";
        else if (p >= 80 && p <= 89)
            f = "INDUSTRIAL";
        else if (p >= 90 && p <= 99)
            f = "ELECTRONICA";
        else if (p >= 100)
            f = "SISTEMAS";
        else
            f = "NINGUNA";
        System.out.println("\nFacultad: " + f);
        scanner.close();
    }
}
