/// <summary>
/// Problema 102: Ordene 4 números usando el método de ordenación por intercambio (burbuja). Cree un procedimiento para resolver el problema.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo09
{
    class Problema102
    {
        public static void Ordenar(int[] n)
        {
            int ls = 3;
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
        }

        static void Main(string[] args)
        {
            int[] n = new int[4];
            for (int i = 0; i <= 3; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            Ordenar(n);
            Console.WriteLine();
            Console.WriteLine("Ordenado");
            for (int i = 0; i <= 3; i++)
            {
                Console.WriteLine($"Numero {i + 1}: {n[i]}");
            }
        }
    }
}
