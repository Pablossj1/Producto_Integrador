//! Problema 66: Hallar cuántos múltiplos de M hay en un rango de números enteros.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let ni: i32 = read_line("Num. Inicial: ").parse().unwrap_or(0);
    let nf: i32 = read_line("Num. Final: ").parse().unwrap_or(0);
    let nm: i32 = read_line("Num. Multiplo: ").parse().unwrap_or(1);
    let mut c = 0;
    for i in ni..=nf {
        if i % nm == 0 {
            c += 1;
        }
    }
    println!("\nCantidad: {}", c);
}
