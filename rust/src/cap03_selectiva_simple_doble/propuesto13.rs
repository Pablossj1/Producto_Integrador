//! Propuesto 13: Determinar si dos números son iguales o diferentes

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: f64 = read_line("Ingrese el primer número: ").parse().unwrap_or(0.0);
    let b: f64 = read_line("Ingrese el segundo número: ").parse().unwrap_or(0.0);
    if a == b {
        println!("Los números son iguales.");
    } else {
        println!("Los números son diferentes.");
    }
}
