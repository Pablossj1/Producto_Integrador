/// <summary>
/// Propuesto 80: Multiplicación de dos matrices 2x2 usando una función
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto80
    {
        static double[,] MultiplicarMatrices(double[,] a, double[,] b)
        {
            double[,] c = new double[2, 2];
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    c[i, j] = a[i, 0] * b[0, j] + a[i, 1] * b[1, j];
                }
            }
            return c;
        }

        static void Main(string[] args)
        {
            double[,] a = new double[2, 2];
            double[,] b = new double[2, 2];

            Console.WriteLine("Ingrese los elementos de la matriz A (2x2):");
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"A[{i}][{j}]: ");
                    a[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }

            Console.WriteLine("Ingrese los elementos de la matriz B (2x2):");
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"B[{i}][{j}]: ");
                    b[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }

            double[,] c = MultiplicarMatrices(a, b);
            Console.WriteLine("Matriz resultante C = A * B:");
            for (int i = 0; i < 2; i++)
            {
                Console.WriteLine($"{c[i, 0]:F2}\t{c[i, 1]:F2}");
            }
        }
    }
}
