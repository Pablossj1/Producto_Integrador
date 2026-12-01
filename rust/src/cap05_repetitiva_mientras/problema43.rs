//! Problema 43: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Mientras).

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
    let mut cp = 0;
    let mut i = ni + 1;
    while i < nf {
        if i % 2 == 0 {
            cp += 1;
        }
        i += 1;
    }
    println!("\nCant. Pares: {}", cp);
}
