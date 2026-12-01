//! Problema 87: Ingrese su nombre y apellido, y obtenga esa información en mayúscula y separada por una coma: XXXXX, XXXXX.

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
    let ape = read_line("Apellido: ");
    let nomape = format!("{}, {}", nom, ape).to_uppercase();
    println!();
    println!("Nombre y Apellido: {}", nomape);
}
