//! Problema 2: Hallar el cociente y el residuo (resto) de dos números enteros.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n1: i32 = read_line("Numero 1: ").parse().unwrap_or(0);
    let n2: i32 = read_line("Numero 2: ").parse().unwrap_or(1);
    let c = n1 / n2;
    let r = n1 % n2;
    println!("\nCociente: {}", c);
    println!("Residuo: {}", r);
}
