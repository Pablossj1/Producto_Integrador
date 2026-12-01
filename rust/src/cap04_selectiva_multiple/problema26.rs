//! Problema 26: Al ingresar un número entre 1 y 4, devolver la estación del año.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let e = match n {
        1 => "VERANO",
        2 => "OTOÑO",
        3 => "INVIERNO",
        4 => "PRIMAVERA",
        _ => "",
    };
    println!("\nEstacion: {}", e);
}
