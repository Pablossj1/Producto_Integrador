//! Problema 61: Hallar el cuadrado de un número usando relación N^2 = 1 + 3 + 5 + ... + (2N-1).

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
    let mut c = 0;
    for i in 1..=n {
        c += 2 * i - 1;
    }
    println!("\nCuadrado: {}", c);
}
