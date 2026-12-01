//! Problema 17: Dado un número, devolver el doble si el número no es par; caso contrario, el triple.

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
    let r = if n % 2 != 0 { n * 2 } else { n * 3 };
    println!("\nResultado: {}", r);
}
