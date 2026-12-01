/// <summary>
/// Propuesto 56: Ingrese 6 números en una matriz de 3x2 y obtenga la suma de cada fila.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto56
    {
        public static void Main(string[] args)
        {
            double[,] m = new double[3, 2];
            for (int i = 0; i < 3; i++)
            {
                for (int j = 0; j < 2; j++)
                {
                    Console.Write($"Matriz[{i}][{j}]: ");
                    m[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }
            Console.WriteLine();
            for (int i = 0; i < 3; i++)
            {
                double sumaFila = 0;
                for (int j = 0; j < 2; j++)
                {
                    sumaFila += m[i, j];
                }
                Console.WriteLine($"Suma fila {i + 1}: {sumaFila:F2}");
            }
        }
    }
}
