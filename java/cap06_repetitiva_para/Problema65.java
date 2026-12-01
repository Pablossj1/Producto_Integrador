package cap06_repetitiva_para;

/**
 * Problema 65: Dado un rango numérico entero, obtener cantidad de positivos y negativos que existen en el rango.
 */
import java.util.Scanner;

public class Problema65 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Num. Inicial: ");
        int ni = scanner.nextInt();
        System.out.print("Num. Final: ");
        int nf = scanner.nextInt();
        int cp = 0, cn = 0;
        for (int i = ni; i <= nf; i++) {
            if (i != 0) {
                if (i < 0) {
                    cn += 1;
                } else {
                    cp += 1;
                }
            }
        }
        System.out.println("\nCant. Positivo: " + cp);
        System.out.println("Cant. Negativo: " + cn);
        scanner.close();
    }
}
