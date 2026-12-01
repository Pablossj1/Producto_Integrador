//! Propuesto 63: Reemplazar espacios en blanco por asteriscos

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim_end_matches(&['\r', '\n'][..]).to_string()
}

pub fn main() {
    let frase = read_line("Ingrese una frase: ");
    let resultado = frase.replace(' ', "*");
    println!("Resultado: {}", resultado);
}
