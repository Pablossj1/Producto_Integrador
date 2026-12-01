//! Problema 46: Dado un número, determinar la cantidad de dígitos pares que contiene (Mientras).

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
    let mut c = 0;
    while n > 0 {
        let d = n % 10;
        if d % 2 == 0 {
            c += 1;
        }
        n /= 10;
    }
    println!("\nCant. Digito pares: {}", c);
}
