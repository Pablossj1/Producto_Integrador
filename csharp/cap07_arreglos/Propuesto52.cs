/// <summary>
/// Propuesto 52: Dados 4 números, almacénelos en un vector, obtenga el número mayor y menor.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto52
    {
        public static void Main(string[] args)
        {
            double[] v = new double[4];
            for (int i = 0; i < 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                v[i] = double.Parse(Console.ReadLine() ?? "0");
            }
            double mayor = v[0];
            double menor = v[0];
            for (int i = 1; i < 4; i++)
            {
                if (v[i] > mayor) mayor = v[i];
                if (v[i] < menor) menor = v[i];
            }
            Console.WriteLine($"\nMayor: {mayor}");
            Console.WriteLine($"Menor: {menor}");
        }
    }
}
