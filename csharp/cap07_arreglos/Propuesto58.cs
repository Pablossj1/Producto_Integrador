/// <summary>
/// Propuesto 58: En una matriz de 2x3 ingrese 6 números, multiplique su contenido por un valor K y obtenga la suma de la matriz resultante.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto58
    {
        public static void Main(string[] args)
        {
            double[,] m = new double[2, 3];
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 3; j++)
                {
                    Console.Write($"Matriz[{i}][{j}]: ");
                    m[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }
            Console.Write("Valor K: ");
            double k = double.Parse(Console.ReadLine() ?? "0");
            double suma = 0;
            Console.WriteLine("\nMatriz resultante:");
            for (int i = 0; i < 2; i++)
            {
                for (int j = 0; j < 3; j++)
                {
                    m[i, j] *= k;
                    suma += m[i, j];
                    Console.Write($"{m[i, j],8:F2} ");
                }
                Console.WriteLine();
            }
            Console.WriteLine($"\nSuma de la matriz resultante: {suma:F2}");
        }
    }
}
