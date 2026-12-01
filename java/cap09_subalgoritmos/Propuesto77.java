package cap09_subalgoritmos;

/**
 * Propuesto 77: Descuento o recargo según tipo de cliente y forma de pago usando funciones
 */
import java.util.Scanner;

public class Propuesto77 {
    public static double descuento(char tipo) {
        if (tipo == 'G') return 0.15;
        if (tipo == 'A') return 0.20;
        return 0.0;
    }

    public static double recargo(char tipo) {
        if (tipo == 'G') return 0.10;
        if (tipo == 'A') return 0.05;
        return 0.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el monto de compra: ");
        double monto = sc.nextDouble();
        System.out.print("Tipo de cliente (G: General, A: Afiliado): ");
        char tipo = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Forma de pago (C: Contado, P: Plazos): ");
        char forma = Character.toUpperCase(sc.next().charAt(0));

        if (forma == 'C') {
            double ajuste = monto * descuento(tipo);
            double total = monto - ajuste;
            System.out.printf("Descuento aplicado: %.2f%n", ajuste);
            System.out.printf("Total a pagar: %.2f%n", total);
        } else if (forma == 'P') {
            double ajuste = monto * recargo(tipo);
            double total = monto + ajuste;
            System.out.printf("Recargo aplicado: %.2f%n", ajuste);
            System.out.printf("Total a pagar: %.2f%n", total);
        } else {
            System.out.println("Forma de pago inválida.");
        }
        sc.close();
    }
}
