//! Problema 30: Al ingresar el número de un mes, devolver la estación del año.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let m: i32 = read_line("Mes: ").parse().unwrap_or(0);
    let e = match m {
        1 | 2 | 3 => "VERANO",
        4 | 5 | 6 => "OTOÑO",
        7 | 8 | 9 => "INVIERNO",
        10 | 11 | 12 => "PRIMAVERA",
        _ => "",
    };
    println!("\nEstacion: {}", e);
}
