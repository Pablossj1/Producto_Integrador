package cap03_selectiva_simple_doble;

/**
 * Problema 19: Un restaurante ofrece descuento del 10% hasta S/.100.00 y 20% para consumos mayores. Impuesto 19%.
 */
import java.util.Scanner;

public class Problema19 {
    public static void main(String[] args) {
        final float D1 = 0.1F;
        final float D2 = 0.2F;
        final float IGV = 0.19F;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Consumo: ");
        float c = scanner.nextFloat();
        float m_d, m_igv, p;
        if (c <= 100) {
            m_d = c * D1;
        } else {
            m_d = c * D2;
        }
        m_igv = (c - m_d) * IGV;
        p = c - m_d + m_igv;
        System.out.println("\nMonto descuento: " + m_d);
        System.out.println("Impuesto IGV: " + m_igv);
        System.out.println("Importe a pagar: " + p);
        scanner.close();
    }
}
