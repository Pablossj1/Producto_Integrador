//! Problema 58: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Para).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut ni: i32 = read_line("Num. Inicial: ").parse().unwrap_or(0);
    let mut nf: i32 = read_line("Num. Final: ").parse().unwrap_or(0);
    ni += 1;
    nf -= 1;
    let mut cp = 0;
    for i in ni..=nf {
        if i % 2 == 0 {
            cp += 1;
        }
    }
    println!("\nCant. Pares: {}", cp);
}
