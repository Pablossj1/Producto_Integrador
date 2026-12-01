//! Problema 45: Dado un número, determinar cuántos dígitos tiene (Mientras).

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
        n /= 10;
        c += 1;
    }
    println!("\nCant. Digitos: {}", c);
}
