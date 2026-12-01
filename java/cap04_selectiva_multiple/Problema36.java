package cap04_selectiva_multiple;

/**
 * Problema 36: Precio a pagar según producto (1..3) y calidad (1..3).
 */
import java.util.Scanner;

public class Problema36 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Calidad: ");
        int c = scanner.nextInt();
        System.out.print("Producto: ");
        int p = scanner.nextInt();
        int precio = 0;
        switch (c) {
            case 1:
                switch (p) {
                    case 1: precio = 5000; break;
                    case 2: precio = 4500; break;
                    case 3: precio = 4000; break;
                }
                break;
            case 2:
                switch (p) {
                    case 1: precio = 4500; break;
                    case 2: precio = 4000; break;
                    case 3: precio = 3500; break;
                }
                break;
            case 3:
                switch (p) {
                    case 1: precio = 4000; break;
                    case 2: precio = 3500; break;
                    case 3: precio = 3000; break;
                }
                break;
        }
        System.out.println("\nPrecio: " + precio);
        scanner.close();
    }
}
