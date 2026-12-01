package cap04_selectiva_multiple;

/**
 * Problema 39: Dada una fecha válida, halle la fecha del siguiente día.
 */
import java.util.Scanner;

public class Problema39 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Dia: ");
        int d = scanner.nextInt();
        System.out.print("Mes: ");
        int m = scanner.nextInt();
        System.out.print("Año: ");
        int a = scanner.nextInt();

        int dmax = 0;
        switch (m) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                dmax = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                dmax = 30;
                break;
            case 2:
                if (a % 4 == 0 && (a % 100 != 0 || a % 400 == 0))
                    dmax = 29;
                else
                    dmax = 28;
                break;
        }

        d = d + 1;
        if (d > dmax) {
            d = 1;
            m += 1;
            if (m == 13) {
                m = 1;
                a++;
            }
        }

        System.out.println("\nDia: " + d);
        System.out.println("Mes: " + m);
        System.out.println("Año: " + a);
        scanner.close();
    }
}
