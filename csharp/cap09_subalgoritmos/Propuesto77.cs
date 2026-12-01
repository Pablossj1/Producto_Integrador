/// <summary>
/// Propuesto 77: Descuento o recargo según tipo de cliente y forma de pago usando funciones
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto77
    {
        static double Descuento(char tipo)
        {
            if (tipo == 'G') return 0.15;
            if (tipo == 'A') return 0.20;
            return 0.0;
        }

        static double Recargo(char tipo)
        {
            if (tipo == 'G') return 0.10;
            if (tipo == 'A') return 0.05;
            return 0.0;
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese el monto de compra: ");
            double monto = double.Parse(Console.ReadLine() ?? "0");
            Console.Write("Tipo de cliente (G: General, A: Afiliado): ");
            string tipoStr = (Console.ReadLine() ?? "G").Trim().ToUpper();
            char tipo = tipoStr.Length > 0 ? tipoStr[0] : 'G';
            Console.Write("Forma de pago (C: Contado, P: Plazos): ");
            string formaStr = (Console.ReadLine() ?? "C").Trim().ToUpper();
            char forma = formaStr.Length > 0 ? formaStr[0] : 'C';

            if (forma == 'C')
            {
                double ajuste = monto * Descuento(tipo);
                double total = monto - ajuste;
                Console.WriteLine($"Descuento aplicado: {ajuste:F2}");
                Console.WriteLine($"Total a pagar: {total:F2}");
            }
            else if (forma == 'P')
            {
                double ajuste = monto * Recargo(tipo);
                double total = monto + ajuste;
                Console.WriteLine($"Recargo aplicado: {ajuste:F2}");
                Console.WriteLine($"Total a pagar: {total:F2}");
            }
            else
            {
                Console.WriteLine("Forma de pago inválida.");
            }
        }
    }
}
