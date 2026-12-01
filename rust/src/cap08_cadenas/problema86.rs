//! Problema 86: Dado un nombre, obtener la cantidad de caracteres que contiene.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let nom = read_line("Nombre: ");
    let can = nom.chars().count();
    println!();
    println!("Cantidad: {}", can);
}
