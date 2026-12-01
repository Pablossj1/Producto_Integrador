package cap04_selectiva_multiple;

/**
 * Problema 26: Al ingresar un número entre 1 y 4, devolver la estación del año.
 */
import java.util.Scanner;

public class Problema26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        String e = "";
        switch (n) {
            case 1: e = "VERANO"; break;
            case 2: e = "OTOÑO"; break;
            case 3: e = "INVIERNO"; break;
            case 4: e = "PRIMAVERA"; break;
        }
        System.out.println("\nEstacion: " + e);
        scanner.close();
    }
}
