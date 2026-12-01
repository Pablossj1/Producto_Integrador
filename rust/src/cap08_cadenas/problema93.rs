//! Problema 93: Determine cuántas veces se repite una letra en una frase dada.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let f = read_line("Frase: ");
    let l = read_line("Letra: ");
    let target = l.chars().next().unwrap_or(' ').to_ascii_uppercase();
    let mut c = 0;
    for ch in f.chars() {
        if ch.to_ascii_uppercase() == target {
            c += 1;
        }
    }
    println!();
    println!("Cantidad: {}", c);
}
