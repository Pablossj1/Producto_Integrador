/// <summary>
/// Problema 72: Dados 5 números, obtener el número mayor.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema72
    {
        static void Main(string[] args)
        {
            int[] n = new int[5];
            for (int i = 0; i <= 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            int m = n[0];
            for (int i = 0; i <= 4; i++)
            {
                if (n[i] > m)
                {
                    m = n[i];
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Mayor: {m}");
        }
    }
}
