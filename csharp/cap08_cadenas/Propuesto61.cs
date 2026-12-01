/// <summary>
/// Propuesto 61: Mensaje de bienvenida personalizado
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto61
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese su nombre: ");
            string nombre = (Console.ReadLine() ?? "").Trim();
            string mensaje = $"Bienvenido: Sr(a) {nombre}, a su tienda de preferencia";
            Console.WriteLine(mensaje);
        }
    }
}
