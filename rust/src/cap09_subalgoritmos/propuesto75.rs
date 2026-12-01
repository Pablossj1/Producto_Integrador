//! Propuesto 75: Clasificar un carácter usando un procedimiento

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim_end_matches(&['\r', '\n'][..]).to_string()
}

fn clasificar_caracter(c: char, tipo: &mut String) {
    let lower = c.to_ascii_lowercase();
    let res = if matches!(lower, 'a' | 'e' | 'i' | 'o' | 'u') {
        "Vocal"
    } else if c.is_uppercase() {
        "Letra mayúscula"
    } else if c.is_lowercase() {
        "Letra minúscula"
    } else if c.is_ascii_digit() {
        "Número"
    } else {
        "Símbolo"
    };
    *tipo = res.to_string();
}

pub fn main() {
    let entrada = read_line("Ingrese un carácter: ");
    match entrada.chars().next() {
        None => println!("No se ingresó ningún carácter."),
        Some(c) => {
            let mut tipo = String::new();
            clasificar_caracter(c, &mut tipo);
            println!("El carácter '{}' es: {}", c, tipo);
        }
    }
}
