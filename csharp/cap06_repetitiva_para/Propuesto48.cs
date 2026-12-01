/// <summary>
/// Propuesto 48: Calcule de cuántas formas se pueden ordenar n objetos (permutaciones = n!).
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto48
    {
        public static void Main(string[] args)
        {
            Console.Write("Cantidad de objetos (n): ");
            int n = int.Parse(Console.ReadLine() ?? "0");
            long perm = 1;
            for (int i = 1; i <= n; i++)
            {
                perm *= i;
            }
            Console.WriteLine($"\nFormas de ordenar {n} objetos ({n}!): {perm}");
        }
    }
}
