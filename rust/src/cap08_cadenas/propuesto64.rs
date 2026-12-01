//! Propuesto 64: Determinar si una letra está en minúscula o mayúscula

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim_end_matches(&['\r', '\n'][..]).to_string()
}

pub fn main() {
    let entrada = read_line("Ingrese una letra: ");
    match entrada.chars().next() {
        None => println!("No se ingresó ningún carácter."),
        Some(letra) if letra.is_uppercase() => println!("La letra '{}' está en MAYÚSCULA.", letra),
        Some(letra) if letra.is_lowercase() => println!("La letra '{}' está en minúscula.", letra),
        Some(letra) => println!("El carácter '{}' no es una letra.", letra),
    }
}
