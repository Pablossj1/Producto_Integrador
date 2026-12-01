//! Problema 31: Dada la nota promedio de un alumno, obtener la categoría.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let p: i32 = read_line("Promedio: ").parse().unwrap_or(-1);
    let c = match p {
        0..=5 => "PESIMO",
        6..=10 => "MALO",
        11..=14 => "REGULAR",
        15..=17 => "BUENO",
        18..=20 => "EXCELENTE",
        _ => "",
    };
    println!("\nCategoria: {}", c);
}
