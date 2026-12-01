/// <summary>
/// Propuesto 55: Ingrese 6 números en un vector y determine cuántos números repetidos existen.
/// </summary>
using System;

namespace FundamentosProgramacion.cap07_arreglos
{
    public class Propuesto55
    {
        public static void Main(string[] args)
        {
            int[] v = new int[6];
            bool[] contado = new bool[6];
            for (int i = 0; i < 6; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                v[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            int valoresDistintosRepetidos = 0;
            int totalRepeticiones = 0;
            for (int i = 0; i < 6; i++)
            {
                if (!contado[i])
                {
                    int ocurrencias = 1;
                    for (int j = i + 1; j < 6; j++)
                    {
                        if (v[j] == v[i])
                        {
                            ocurrencias++;
                            contado[j] = true;
                        }
                    }
                    if (ocurrencias > 1)
                    {
                        valoresDistintosRepetidos++;
                        totalRepeticiones += (ocurrencias - 1);
                    }
                }
            }
            Console.WriteLine($"\nCantidad de valores distintos que se repiten: {valoresDistintosRepetidos}");
            Console.WriteLine($"Total de repeticiones excedentes: {totalRepeticiones}");
        }
    }
}
