//! Problema 33: Determinar facultad según puntaje de ingreso.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let p: i32 = read_line("Puntaje: ").parse().unwrap_or(0);
    let f = if p >= 70 && p <= 79 {
        "CIENCIAS"
    } else if p >= 80 && p <= 89 {
        "INDUSTRIAL"
    } else if p >= 90 && p <= 99 {
        "ELECTRONICA"
    } else if p >= 100 {
        "SISTEMAS"
    } else {
        "NINGUNA"
    };
    println!("\nFacultad: {}", f);
}
