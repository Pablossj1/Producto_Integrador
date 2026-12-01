package cap04_selectiva_multiple;

/**
 * Propuesto 26: Una frutería ofrece manzanas con descuento según kilos. Ingresar kilos y precio por kilo, determinar cuánto pagará.
 */
import java.util.Scanner;

public class Propuesto26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Kilos de manzanas: ");
        double kilos = scanner.nextDouble();
        System.out.print("Precio por kilo: ");
        double precio = scanner.nextDouble();

        double porcentaje;
        if (kilos <= 2.0) {
            porcentaje = 0.0;
        } else if (kilos <= 5.0) {
            porcentaje = 0.10;
        } else if (kilos <= 10.0) {
            porcentaje = 0.20;
        } else {
            porcentaje = 0.30;
        }

        double subtotal = kilos * precio;
        double descuento = subtotal * porcentaje;
        double total = subtotal - descuento;
        System.out.printf("\nSubtotal: %.2f%n", subtotal);
        System.out.printf("Descuento (%.0f%%): %.2f%n", porcentaje * 100, descuento);
        System.out.printf("Total a pagar: %.2f%n", total);
        scanner.close();
    }
}
