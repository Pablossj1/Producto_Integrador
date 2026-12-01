/// <summary>
/// Propuesto 43: Dado un rango numérico entero positivo a y b, obtener la suma y la cantidad de los números pares, impares y múltiplos de 3.
/// </summary>
using System;

namespace FundamentosProgramacion.cap06_repetitiva_para
{
    public class Propuesto43
    {
        public static void Main(string[] args)
        {
            Console.Write("Ingrese inicio del rango (a): ");
            int a = int.Parse(Console.ReadLine() ?? "0");
            Console.Write("Ingrese fin del rango (b): ");
            int b = int.Parse(Console.ReadLine() ?? "0");
            if (a > b)
            {
                int temp = a;
                a = b;
                b = temp;
            }
            long sumaPares = 0, sumaImpares = 0, sumaMult3 = 0;
            int cantPares = 0, cantImpares = 0, cantMult3 = 0;
            for (int i = a; i <= b; i++)
            {
                if (i % 2 == 0)
                {
                    sumaPares += i;
                    cantPares++;
                }
                else
                {
                    sumaImpares += i;
                    cantImpares++;
                }
                if (i % 3 == 0)
                {
                    sumaMult3 += i;
                    cantMult3++;
                }
            }
            Console.WriteLine($"\nPares       -> Cantidad: {cantPares}, Suma: {sumaPares}");
            Console.WriteLine($"Impares     -> Cantidad: {cantImpares}, Suma: {sumaImpares}");
            Console.WriteLine($"Multiplos 3 -> Cantidad: {cantMult3}, Suma: {sumaMult3}");
        }
    }
}
