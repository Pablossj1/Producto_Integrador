package cap03_selectiva_simple_doble;

/**
 * Problema 25: Dada la hora, minuto y segundo, encuentre la hora del siguiente segundo.
 */
import java.util.Scanner;

public class Problema25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Hora: ");
        int h = scanner.nextInt();
        System.out.print("Minuto: ");
        int m = scanner.nextInt();
        System.out.print("Segundo: ");
        int s = scanner.nextInt();

        s += 1;
        if (s == 60) {
            s = 0;
            m += 1;
            if (m == 60) {
                m = 0;
                h += 1;
                if (h == 24) {
                    h = 0;
                }
            }
        }
        System.out.println("\nHora: " + h);
        System.out.println("Minuto: " + m);
        System.out.println("Segundo: " + s);
        scanner.close();
    }
}
