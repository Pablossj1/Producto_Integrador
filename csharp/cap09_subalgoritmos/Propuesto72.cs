/// <summary>
/// Propuesto 72: Promedio de las dos notas mayores usando un procedimiento
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto72
    {
        static void Promedio(double n1, double n2, double n3, out double prom)
        {
            double menor = Math.Min(n1, Math.Min(n2, n3));
            prom = (n1 + n2 + n3 - menor) / 2.0;
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese la nota 1: ");
            double n1 = double.Parse(Console.ReadLine() ?? "0");
            Console.Write("Ingrese la nota 2: ");
            double n2 = double.Parse(Console.ReadLine() ?? "0");
            Console.Write("Ingrese la nota 3: ");
            double n3 = double.Parse(Console.ReadLine() ?? "0");
            Promedio(n1, n2, n3, out double prom);
            Console.WriteLine($"Promedio de las dos notas mayores: {prom:F2}");
        }
    }
}
