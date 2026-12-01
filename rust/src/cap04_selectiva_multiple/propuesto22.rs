//! Propuesto 22: Lea un número del 1 al 7 y devuelva el día de la semana, considere que 1 es Domingo.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let dia: i32 = read_line("Numero de dia (1-7): ").parse().unwrap_or(0);
    let nombre = match dia {
        1 => "Domingo",
        2 => "Lunes",
        3 => "Martes",
        4 => "Miercoles",
        5 => "Jueves",
        6 => "Viernes",
        7 => "Sabado",
        _ => "Dia invalido",
    };
    println!("\nDia: {}", nombre);
}
