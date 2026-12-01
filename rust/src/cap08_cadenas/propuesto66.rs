//! Propuesto 66: Determinar si una palabra es palíndromo

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let palabra = read_line("Ingrese una palabra: ");
    let limpia = palabra.to_lowercase();
    let invertida: String = limpia.chars().rev().collect();

    if !limpia.is_empty() && limpia == invertida {
        println!("La palabra '{}' ES palíndromo.", palabra);
    } else {
        println!("La palabra '{}' NO es palíndromo.", palabra);
    }
}
