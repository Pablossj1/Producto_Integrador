/// <summary>
/// Problema 85: Almacene 9 números en una matriz de 3x3 y obtenga los números ordenados.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema85
    {
        static void Main(string[] args)
        {
            int[,] n = new int[3, 3];
            int[] o = new int[9];
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    Console.Write($"Numero ({i},{j}): ");
                    n[i, j] = int.Parse(Console.ReadLine() ?? "0");
                }
            }
            int x = 0;
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    o[x] = n[i, j];
                    x++;
                }
            }
            int ls = o.Length - 1;
            for (int i = 0; i <= ls - 1; i++)
            {
                for (int j = 0; j <= ls - 1; j++)
                {
                    if (o[j] > o[j + 1])
                    {
                        int tmp = o[j + 1];
                        o[j + 1] = o[j];
                        o[j] = tmp;
                    }
                }
            }
            x = 0;
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    n[i, j] = o[x];
                    x++;
                }
            }
            Console.WriteLine();
            Console.WriteLine("Ordenado");
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    Console.WriteLine($"Numero ({i},{j}): {n[i, j]}");
                }
            }
        }
    }
}
