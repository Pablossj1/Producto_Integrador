/// <summary>
/// Problema 82: Dado la matriz A de 2x2, la matriz B de 2x2; obtenga la suma de dichas matriz.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema82
    {
        static void Main(string[] args)
        {
            int[,] a = new int[2, 2];
            int[,] b = new int[2, 2];
            int[,] c = new int[2, 2];
            Console.WriteLine("Arreglos A:");
            Console.WriteLine("===========");
            for (int i = 0; i <= 1; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    Console.Write($"Numero ({i},{j}): ");
                    a[i, j] = int.Parse(Console.ReadLine() ?? "0");
                }
            }
            Console.WriteLine();
            Console.WriteLine("Arreglos B:");
            Console.WriteLine("===========");
            for (int i = 0; i <= 1; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    Console.Write($"Numero ({i},{j}): ");
                    b[i, j] = int.Parse(Console.ReadLine() ?? "0");
                }
            }
            for (int i = 0; i <= 1; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    c[i, j] = a[i, j] + b[i, j];
                }
            }
            Console.WriteLine();
            Console.WriteLine("Arreglos C:");
            Console.WriteLine("===========");
            for (int i = 0; i <= 1; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    Console.WriteLine($"Numero ({i},{j}): {c[i, j]}");
                }
            }
        }
    }
}
