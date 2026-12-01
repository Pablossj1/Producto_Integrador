package cap03_selectiva_simple_doble;

/**
 * Propuesto 17: Calcular saldo actual según movimiento de retiro o depósito
 */
import java.util.Scanner;

public class Propuesto17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el saldo anterior: ");
        double saldoAnterior = sc.nextDouble();
        System.out.print("Ingrese el tipo de movimiento ('R' retiro, 'D' depósito): ");
        String tipoStr = sc.next().trim().toUpperCase();
        char tipo = tipoStr.isEmpty() ? ' ' : tipoStr.charAt(0);
        System.out.print("Ingrese el monto de la transacción: ");
        double monto = sc.nextDouble();
        if (tipo == 'R') {
            double saldoActual = saldoAnterior - monto;
            System.out.printf("Saldo actual: %.2f%n", saldoActual);
        } else if (tipo == 'D') {
            double saldoActual = saldoAnterior + monto;
            System.out.printf("Saldo actual: %.2f%n", saldoActual);
        } else {
            System.out.println("Tipo de movimiento no válido.");
        }
        sc.close();
    }
}
