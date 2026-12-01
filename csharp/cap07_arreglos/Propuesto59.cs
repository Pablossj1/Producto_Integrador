/// <summary>
/// Propuesto 59: Cree una matriz A de 2x2, otra B de 2x2 y obtenga una matriz C = A * B (multiplicación matricial).
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto59
    {
        public static void Main(string[] args)
        {
            double[,] a = new double[2, 2];
            double[,] b = new double[2, 2];
            double[,] c = new double[2, 2];
            Console.WriteLine("Ingrese matriz A (2x2):");
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"A[{i}][{j}]: ");
                    a[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }
            Console.WriteLine("Ingrese matriz B (2x2):");
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"B[{i}][{j}]: ");
                    b[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    c[i, j] = 0;
                    for (int k = 0; k < 2; k++)
                    {
                        c[i, j] += a[i, k] * b[k, j];
                    }
                }
            }
            Console.WriteLine("\nMatriz C = A * B:");
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"{c[i, j],8:F2} ");
                }
                Console.WriteLine();
            }
        }
    }
}
