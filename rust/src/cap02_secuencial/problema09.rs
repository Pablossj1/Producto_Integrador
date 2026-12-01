//! Problema 9: Crear un programa para encontrar el área de un círculo.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    const PI: f64 = 3.14159;
    let r: f64 = read_line("Radio: ").parse().unwrap_or(0.0);
    let a = PI * r.powi(2);
    println!("\nArea: {:.4}", a);
}
