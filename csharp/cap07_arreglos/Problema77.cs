/// <summary>
/// Problema 77: Ordene 4 números usando el método de ordenación por intercambio (burbuja).
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema77
    {
        static void Main(string[] args)
        {
            int[] n = new int[4];
            for (int i = 0; i <= 3; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            int ls = n.Length - 1;
            for (int i = 0; i <= ls - 1; i++)
            {
                for (int j = 0; j <= ls - 1; j++)
                {
                    if (n[j] > n[j + 1])
                    {
                        int tmp = n[j];
                        n[j] = n[j + 1];
                        n[j + 1] = tmp;
                    }
                }
            }
            Console.WriteLine();
            Console.WriteLine("Ordenado");
            for (int i = 0; i <= 3; i++)
            {
                Console.WriteLine($"Numero {i + 1}: {n[i]}");
            }
        }
    }
}
