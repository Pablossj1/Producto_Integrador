//! Propuesto 39: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de Euclides (divisiones sucesivas).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: i32 = read_line("Primer numero: ").parse().unwrap_or(0);
    let b: i32 = read_line("Segundo numero: ").parse().unwrap_or(0);

    let mut x = a.abs();
    let mut y = b.abs();
    while y != 0 {
        let r = x % y;
        x = y;
        y = r;
    }

    println!("\nMCD (Euclides): {}", x);
}
