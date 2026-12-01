//! Propuesto 69: Encriptar una frase sumando 2 posiciones ASCII

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim_end_matches(&['\r', '\n'][..]).to_string()
}

pub fn main() {
    let frase = read_line("Ingrese la frase a encriptar: ");
    let encriptada: String = frase
        .chars()
        .map(|c| char::from_u32((c as u32) + 2).unwrap_or(c))
        .collect();
    println!("Frase encriptada: {}", encriptada);
}
