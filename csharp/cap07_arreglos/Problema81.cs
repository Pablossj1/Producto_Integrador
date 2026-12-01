/// <summary>
/// Problema 81: Busque un número dentro de una matriz de 4x3, determine la posición y si existe o no el número buscado, use el método de búsqueda secuencial.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo07
{
    class Problema81
    {
        static void Main(string[] args)
        {
            int[,] n = new int[4, 3];
            for (int i = 0; i <= 3; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    Console.Write($"Numero ({i},{j}): ");
                    n[i, j] = int.Parse(Console.ReadLine() ?? "0");
                }
            }
            Console.Write("Numero a buscar: ");
            int nb = int.Parse(Console.ReadLine() ?? "0");
            string r = "NO EXISTE";
            int p1 = -1;
            int p2 = -1;
            for (int i = 0; i <= 3; i++)
            {
                for (int j = 0; j <= 2; j++)
                {
                    if (n[i, j] == nb)
                    {
                        r = "SI EXISTE";
                        p1 = i;
                        p2 = j;
                        break;
                    }
                }
                if (r == "SI EXISTE")
                {
                    break;
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Respuesta: {r}");
            Console.WriteLine($"Posicion 1era Dim.: {p1}");
            Console.WriteLine($"Posicion 2da Dim.: {p2}");
        }
    }
}
