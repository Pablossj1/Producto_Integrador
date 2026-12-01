/// <summary>
/// Problema 74: Dados 5 números, obtener la cantidad de números primos ingresados.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema74
    {
        static void Main(string[] args)
        {
            int[] n = new int[5];
            for (int i = 0; i <= 4; i++)
            {
                Console.Write($"Numero {i + 1}: ");
                n[i] = int.Parse(Console.ReadLine() ?? "0");
            }
            int c = 0;
            for (int i = 0; i <= 4; i++)
            {
                int val = n[i];
                if (val > 1)
                {
                    bool flag = true;
                    for (int j = 2; j <= val / 2; j++)
                    {
                        if (val % j == 0)
                        {
                            flag = false;
                            break;
                        }
                    }
                    if (flag)
                    {
                        c += 1;
                    }
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Cantidad: {c}");
        }
    }
}
