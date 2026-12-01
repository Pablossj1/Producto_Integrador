//! Problema 47: Dado un número, devolver el dígito mayor (Mientras).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut m = 0;
    while n > 0 {
        let d = n % 10;
        if d > m {
            m = d;
        }
        n /= 10;
    }
    println!("\nDigito mayor: {}", m);
}
