//! Problema 12: Determinar si un número entero es positivo, negativo o neutro.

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
    let r = if n > 0 {
        "POSITIVO"
    } else if n < 0 {
        "NEGATIVO"
    } else {
        "NEUTRO"
    };
    println!("\nResultado: {}", r);
}
