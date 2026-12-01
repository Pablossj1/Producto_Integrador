package cap04_selectiva_multiple;

/**
 * Problema 30: Al ingresar el número de un mes, devolver la estación del año.
 */
import java.util.Scanner;

public class Problema30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Mes: ");
        int m = scanner.nextInt();
        String e = "";
        switch (m) {
            case 1:
            case 2:
            case 3:
                e = "VERANO";
                break;
            case 4:
            case 5:
            case 6:
                e = "OTOÑO";
                break;
            case 7:
            case 8:
            case 9:
                e = "INVIERNO";
                break;
            case 10:
            case 11:
            case 12:
                e = "PRIMAVERA";
                break;
        }
        System.out.println("\nEstacion: " + e);
        scanner.close();
    }
}
