package cap03_selectiva_simple_doble;

/**
 * Problema 22: Descuento o recargo según tipo de cliente (G/A) y forma de pago (C/P).
 */
import java.util.Scanner;

public class Problema22 {
    public static void main(String[] args) {
        final float DESC_G = 0.15F;
        final float DESC_A = 0.2F;
        final float REC_G = 0.1F;
        final float REC_A = 0.05F;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Monto de compra: ");
        float mc = scanner.nextFloat();
        System.out.print("Tipo de cliente: ");
        char tc = scanner.next().toUpperCase().charAt(0);
        System.out.print("Forma de pago: ");
        char fp = scanner.next().toUpperCase().charAt(0);

        float m, tp;
        String r;
        if (tc == 'G') {
            if (fp == 'C') {
                m = mc * DESC_G;
                tp = mc - m;
                r = "DESCUENTO 15%";
            } else {
                m = mc * REC_G;
                tp = mc + m;
                r = "RECARGO 10%";
            }
        } else {
            if (fp == 'C') {
                m = mc * DESC_A;
                tp = mc - m;
                r = "DESCUENTO 20%";
            } else {
                m = mc * REC_A;
                tp = mc + m;
                r = "RECARGO 5%";
            }
        }
        System.out.println("\n" + r + ": " + m);
        System.out.println("Total a pagar: " + tp);
        scanner.close();
    }
}
