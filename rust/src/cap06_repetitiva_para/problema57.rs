//! Problema 57: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Para).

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
    let mut c = 0;
    for _ in ni..=nf {
        c += 1;
    }
    println!("\nCantidad: {}", c);
}
