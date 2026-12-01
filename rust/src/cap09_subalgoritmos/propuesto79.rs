//! Propuesto 79: Determinar si una palabra es palíndromo usando una función

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn es_palindromo(palabra: &str) -> bool {
    let limpia = palabra.trim().to_lowercase();
    let invertida: String = limpia.chars().rev().collect();
    !limpia.is_empty() && limpia == invertida
}

pub fn main() {
    let palabra = read_line("Ingrese una palabra: ");
    if es_palindromo(&palabra) {
        println!("La palabra '{}' ES palíndromo.", palabra);
    } else {
        println!("La palabra '{}' NO es palíndromo.", palabra);
    }
}
