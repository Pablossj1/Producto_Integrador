/// <summary>
/// Problema 80: Almacene en una matriz de 3x2, 6 números y obtenga la cantidad de pares e impares.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema80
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
            int cp = 0;
            int ci = 0;
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    if (n[i, j] % 2 == 0)
                    {
                        cp += 1;
                    }
                    else
                    {
                        ci += 1;
                    }
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Cant. Pares: {cp}");
            Console.WriteLine($"Cant. Impares: {ci}");
        }
    }
}
