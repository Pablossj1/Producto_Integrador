/// <summary>
/// Problema 84: Ingrese 6 números en una matriz de 3x2 y ordene los números de cada columna.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema84
    {
        static void Main(string[] args)
        {
            int[,] n = new int[3, 2];
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    Console.Write($"Numero ({i},{j}): ");
                    n[i, j] = int.Parse(Console.ReadLine() ?? "0");
                }
            }
            int ls = 2;
            for (int i = 0; i <= ls - 1; i++)
            {
                for (int j = 0; j <= ls - 1; j++)
                {
                    if (n[j, 0] > n[j + 1, 0])
                    {
                        int tmp = n[j, 0];
                        n[j, 0] = n[j + 1, 0];
                        n[j + 1, 0] = tmp;
                    }
                    if (n[j, 1] > n[j + 1, 1])
                    {
                        int tmp = n[j, 1];
                        n[j, 1] = n[j + 1, 1];
                        n[j + 1, 1] = tmp;
                    }
                }
            }
            Console.WriteLine();
            Console.WriteLine("Ordenado por columnas");
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    Console.WriteLine($"Numero ({i},{j}): {n[i, j]}");
                }
            }
        }
    }
}
