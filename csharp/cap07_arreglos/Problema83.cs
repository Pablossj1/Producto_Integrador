/// <summary>
/// Problema 83: Ingrese 6 números en una matriz de 3x2 y obtenga el numero mayor ingresado.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema83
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
            int m = n[0, 0];
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    if (n[i, j] > m)
                    {
                        m = n[i, j];
                    }
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Mayor: {m}");
        }
    }
}
