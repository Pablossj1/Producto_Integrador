package cap04_selectiva_multiple;

/**
 * Problema 32: Al ingresar el día y el número de un mes, devolver la estación del año.
 */
import java.util.Scanner;

public class Problema32 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Dia: ");
        int d = scanner.nextInt();
        System.out.print("Mes: ");
        int m = scanner.nextInt();
        String e = "";
        switch (m) {
            case 1:
            case 2:
            case 3:
                e = "VERANO";
                if (m == 3 && d > 20) e = "OTOÑO";
                break;
            case 4:
            case 5:
            case 6:
                e = "OTOÑO";
                if (m == 6 && d > 21) e = "INVIERNO";
                break;
            case 7:
            case 8:
            case 9:
                e = "INVIERNO";
                if (m == 9 && d > 22) e = "PRIMAVERA";
                break;
            case 10:
            case 11:
            case 12:
                e = "PRIMAVERA";
                if (m == 12 && d > 20) e = "VERANO";
                break;
        }
        System.out.println("\nEstacion: " + e);
        scanner.close();
    }
}
