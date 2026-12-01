//! Problema 7: Determinar la suma de los N primeros números enteros positivos.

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
    let s = (n * (n + 1)) / 2;
    println!("\nSuma: {}", s);
}
