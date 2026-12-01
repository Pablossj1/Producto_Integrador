/// <summary>
/// Propuesto 51: Dados 4 números, almacénelos en un vector, luego obtenga la suma y el promedio de los valores almacenados.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto51
    {
        public static void Main(string[] args)
        {
            double[] v = new double[4];
            double suma = 0;
            for (int i = 0; i < 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                v[i] = double.Parse(Console.ReadLine() ?? "0");
                suma += v[i];
            }
            double promedio = suma / 4.0;
            Console.WriteLine($"\nSuma: {suma:F2}");
            Console.WriteLine($"Promedio: {promedio:F2}");
        }
    }
}
