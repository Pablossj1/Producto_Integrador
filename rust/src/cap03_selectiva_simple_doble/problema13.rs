//! Problema 13: Dado un caracter determinar si es una vocal.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let line = read_line("Caracter: ");
    let c = line.chars().next().unwrap_or(' ');
    let r = if matches!(c, 'a' | 'A' | 'e' | 'E' | 'i' | 'I' | 'o' | 'O' | 'u' | 'U') {
        "ES VOCAL"
    } else {
        "NO ES VOCAL"
    };
    println!("\nResultado: {}", r);
}
