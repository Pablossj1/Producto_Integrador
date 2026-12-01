/// <summary>
/// Problema 78: Ingrese 6 números en un arreglo de dos dimensiones (matriz) de 3x2 y obtenga la suma de los números ingresados.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema78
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
            int s = 0;
            for (int i = 0; i <= 2; i++)
            {
                for (int j = 0; j <= 1; j++)
                {
                    s += n[i, j];
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Suma: {s}");
        }
    }
}
