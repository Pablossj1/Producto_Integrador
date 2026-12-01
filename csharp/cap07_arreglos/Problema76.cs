/// <summary>
/// Problema 76: Lea 4 números y almacénelos en un vector llamado «A», y otros 4 números en un vector llamado «B», y determine cuántos números de «A» se encuentran en «B».
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema76
    {
        static void Main(string[] args)
        {
            int[] a = new int[4];
            int[] b = new int[4];
            Console.WriteLine("Arreglo A");
            Console.WriteLine("==========");
            for (int i = 0; i <= 3; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                a[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            Console.WriteLine();
            Console.WriteLine("Arreglo B");
            Console.WriteLine("==========");
            for (int i = 0; i <= 3; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                b[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            int c = 0;
            for (int i = 0; i <= 3; i++)
            {
                for (int j = 0; j <= 3; j++)
                {
                    if (a[i] == b[j])
                    {
                        c += 1;
                    }
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Cantidad: {c}");
        }
    }
}
