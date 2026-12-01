/// <summary>
/// Problema 79: Ingrese 12 números en un arreglo bidimensional (matriz) de 4x3, y obtenga la suma de cada columna.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema79
    {
        static void Main(string[] args)
        {
            int[,] n = new int[4, 3];
            for (int i = 0; i <= 3; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    Console.Write($"Numero ({i},{j}): ");
                    n[i, j] = int.Parse(Console.ReadLine() ?? "0");
                }
            }
            int s0 = 0, s1 = 0, s2 = 0;
            for (int i = 0; i <= 3; i++)
            {
                s0 += n[i, 0];
                s1 += n[i, 1];
                s2 += n[i, 2];
            }
            Console.WriteLine();
            Console.WriteLine($"Suma Col. 0: {s0}");
            Console.WriteLine($"Suma Col. 1: {s1}");
            Console.WriteLine($"Suma Col. 2: {s2}");
        }
    }
}
