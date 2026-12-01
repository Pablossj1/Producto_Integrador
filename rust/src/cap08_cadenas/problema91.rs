//! Problema 91: Se desea obtener los N primeros caracteres de un nombre.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n = read_line("Nombre: ");
    let c: usize = read_line("Cantidad: ").parse().unwrap_or(0);
    let r: String = n.chars().take(c).collect();
    println!();
    println!("Respuesta: {}", r);
}
