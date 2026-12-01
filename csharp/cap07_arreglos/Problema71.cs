/// <summary>
/// Problema 71: Dados 5 números, obtener la suma.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema71
    {
        static void Main(string[] args)
        {
            int[] n = new int[5];
            int s = 0;
            for (int i = 0; i <= 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            for (int i = 0; i <= 4; i++)
            {
                s += n[i];
            }
            Console.WriteLine();
            Console.WriteLine($"Suma: {s}");
        }
    }
}
