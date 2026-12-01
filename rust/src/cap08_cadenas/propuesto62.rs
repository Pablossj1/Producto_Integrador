//! Propuesto 62: Invertir un nombre

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim_end_matches(&['\r', '\n'][..]).to_string()
}

pub fn main() {
    let nombre = read_line("Ingrese un nombre: ");
    let invertido: String = nombre.chars().rev().collect();
    println!("Nombre invertido: {}", invertido);
}
