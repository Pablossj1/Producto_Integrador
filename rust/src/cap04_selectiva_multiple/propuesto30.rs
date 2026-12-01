//! Propuesto 30: Dada una fecha (día, mes, año), determine cuántos días faltan para que acabe el año (considere año bisiesto).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let dia: i32 = read_line("Dia: ").parse().unwrap_or(0);
    let mes: usize = read_line("Mes (1-12): ").parse().unwrap_or(0);
    let anio: i32 = read_line("Anio: ").parse().unwrap_or(0);

    let bisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
    let dias_mes = [31, if bisiesto { 29 } else { 28 }, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31];

    if (1..=12).contains(&mes) && dia >= 1 && dia <= dias_mes[mes - 1] {
        let mut transcurridos = dia;
        for d in &dias_mes[..mes - 1] {
            transcurridos += d;
        }
        let total_anio = if bisiesto { 366 } else { 365 };
        let faltan = total_anio - transcurridos;
        println!("\nDias que faltan para acabar el anio: {}", faltan);
    } else {
        println!("\nFecha invalida");
    }
}
