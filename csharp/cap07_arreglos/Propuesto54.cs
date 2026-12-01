/// <summary>
/// Propuesto 54: Ordene 5 números en un vector según la forma que se indique: 'A' (ascendente) o 'D' (descendente).
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto54
    {
        public static void Main(string[] args)
        {
            int[] v = new int[5];
            for (int i = 0; i < 5; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                v[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            Console.Write("Forma de ordenamiento ('A' ascendente / 'D' descendente): ");
            string entrada = (Console.ReadLine() ?? "A").Trim().ToUpper();
            char forma = entrada.Length > 0 ? entrada[0] : 'A';
            for (int i = 0; i < 4; i++)
            {
                for (int j = 0; j < 4 - i; j++)
                {
                    if ((forma == 'A' && v[j] > v[j + 1]) || (forma == 'D' && v[j] < v[j + 1]))
                    {
                        int temp = v[j];
                        v[j] = v[j + 1];
                        v[j + 1] = temp;
                    }
                }
            }
            Console.Write("\nVector ordenado:");
            for (int i = 0; i < 5; i++)
            {
                Console.Write($" {v[i]}");
            }
            Console.WriteLine();
        }
    }
}
