package cap03_selectiva_simple_doble;

/**
 * Problema 21: Al ingresar el valor de una temperatura, obtener el tipo de clima.
 */
import java.util.Scanner;

public class Problema21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Temperatura: ");
        int t = scanner.nextInt();
        String c;
        if (t < 10) {
            c = "FRIO";
        } else if (t <= 20) {
            c = "NUBLADO";
        } else if (t <= 30) {
            c = "CALOR";
        } else {
            c = "TROPICAL";
        }
        System.out.println("\nClima: " + c);
        scanner.close();
    }
}
