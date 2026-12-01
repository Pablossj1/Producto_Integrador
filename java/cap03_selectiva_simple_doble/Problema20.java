package cap03_selectiva_simple_doble;

/**
 * Problema 20: Escala de consumo en restaurante: hasta 100 (10%), mayor a 100 (20%), mayor a 200 (30%).
 */
import java.util.Scanner;

public class Problema20 {
    public static void main(String[] args) {
        final float D1 = 0.1F;
        final float D2 = 0.2F;
        final float D3 = 0.3F;
        final float IGV = 0.19F;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Consumo: ");
        float c = scanner.nextFloat();
        float m_d, m_igv, p;
        if (c > 200) {
            m_d = c * D3;
        } else if (c > 100) {
            m_d = c * D2;
        } else {
            m_d = c * D1;
        }
        m_igv = (c - m_d) * IGV;
        p = c - m_d + m_igv;
        System.out.println("\nMonto descuento: " + m_d);
        System.out.println("Impuesto IGV: " + m_igv);
        System.out.println("Importe a pagar: " + p);
        scanner.close();
    }
}
