/// <summary>
/// Problema 92: Según las siguientes especificaciones, genere un código basado en el nombre ingresado. 1.er carácter del código: Primer carácter del nombre. 2.o carácter del código: Tercer carácter del nombre. 3.er carácter del código: Último carácter del nombre. 4.o carácter del código: Cantidad de caracteres del nombre.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema92
    {
        static void Main(string[] args)
        {
            Console.Write("Nombre: ");
            string n = Console.ReadLine() ?? "";
            string p = n.Length >= 1 ? n.Substring(0, 1) : "";
            string t = n.Length >= 3 ? n.Substring(2, 1) : "";
            string u = n.Length >= 1 ? n.Substring(n.Length - 1, 1) : "";
            string c = (p + t + u + n.Length).ToUpper();
            Console.WriteLine();
            Console.WriteLine($"Codigo: {c}");
        }
    }
}
