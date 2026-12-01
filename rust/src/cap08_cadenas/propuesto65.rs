//! Propuesto 65: Determinar si una palabra existe en una frase

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let frase = read_line("Ingrese una frase: ");
    let palabra = read_line("Ingrese la palabra a buscar: ");
    let objetivo = palabra.to_lowercase();
    let existe = frase
        .split_whitespace()
        .any(|p| p.to_lowercase() == objetivo);

    if existe {
        println!("La palabra '{}' SÍ existe en la frase.", palabra);
    } else {
        println!("La palabra '{}' NO existe en la frase.", palabra);
    }
}
