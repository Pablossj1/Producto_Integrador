/// <summary>
/// Propuesto 57: Ingrese 6 números en una matriz de 3x2 y obtenga el promedio aritmético.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto57
    {
        public static void Main(string[] args)
        {
            double[,] m = new double[3, 2];
            double suma = 0;
            for (int i = 0; i < 3; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"Matriz[{i}][{j}]: ");
                    m[i, j] = double.Parse(Console.ReadLine() ?? "0");
                    suma += m[i, j];
                }
            }
            double promedio = suma / 6.0;
            Console.WriteLine($"\nPromedio aritmetico: {promedio:F2}");
        }
    }
}
