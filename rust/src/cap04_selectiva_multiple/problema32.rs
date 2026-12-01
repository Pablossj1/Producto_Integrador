//! Problema 32: Al ingresar el día y el número de un mes, devolver la estación del año.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let d: i32 = read_line("Dia: ").parse().unwrap_or(0);
    let m: i32 = read_line("Mes: ").parse().unwrap_or(0);
    let mut e = "";
    match m {
        1 | 2 | 3 => {
            e = "VERANO";
            if m == 3 && d > 20 { e = "OTOÑO"; }
        }
        4 | 5 | 6 => {
            e = "OTOÑO";
            if m == 6 && d > 21 { e = "INVIERNO"; }
        }
        7 | 8 | 9 => {
            e = "INVIERNO";
            if m == 9 && d > 22 { e = "PRIMAVERA"; }
        }
        10 | 11 | 12 => {
            e = "PRIMAVERA";
            if m == 12 && d > 20 { e = "VERANO"; }
        }
        _ => {}
    }
    println!("\nEstacion: {}", e);
}
