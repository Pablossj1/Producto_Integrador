/// <summary>
/// Propuesto 60: Cree una matriz de 4x3 y obtenga los números mayores de cada columna.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto60
    {
        public static void Main(string[] args)
        {
            double[,] m = new double[4, 3];
            for (int i = 0; i < 4; i++)
            {
                for (int j = 0; j < 3; j++)
                {
                    Console.Write($"Matriz[{i}][{j}]: ");
                    m[i, j] = double.Parse(Console.ReadLine() ?? "0");
                }
            }
            Console.WriteLine();
            for (int j = 0; j < 3; j++)
            {
                double mayor = m[0, j];
                for (int i = 1; i < 4; i++)
                {
                    if (m[i, j] > mayor)
                    {
                        mayor = m[i, j];
                    }
                }
                Console.WriteLine($"Mayor de columna {j + 1}: {mayor}");
            }
        }
    }
}
