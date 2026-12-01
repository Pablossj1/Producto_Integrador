package cap04_selectiva_multiple;

/**
 * Propuesto 24: Dado el número de un canal de televisión, determine cuál es el nombre del canal.
 */
import java.util.Scanner;

public class Propuesto24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero de canal (2, 4, 5, 7, 9, 13): ");
        int canal = scanner.nextInt();
        String nombre;
        switch (canal) {
            case 2: nombre = "Latina"; break;
            case 4: nombre = "America TV"; break;
            case 5: nombre = "Panamericana"; break;
            case 7: nombre = "TV Peru"; break;
            case 9: nombre = "ATV"; break;
            case 13: nombre = "Global TV"; break;
            default: nombre = "Canal desconocido"; break;
        }
        System.out.println("\nCanal: " + nombre);
        scanner.close();
    }
}
