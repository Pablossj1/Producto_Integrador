//! Problema 64: Calcular suma de la serie s = 1/2 + 2/3 + 3/4 + ... + (n-1)/n.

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
    let mut s: f32 = 0.0;
    for i in 1..n {
        s += (i as f32) / ((i + 1) as f32);
    }
    println!("\nSuma: {}", s);
}
