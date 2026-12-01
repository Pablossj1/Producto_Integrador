//! Propuesto 68: Determinar cuántas palabras se repiten en una frase

use std::collections::HashMap;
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
    let mut frecuencias: HashMap<String, usize> = HashMap::new();

    for p in frase.split_whitespace() {
        *frecuencias.entry(p.to_lowercase()).or_insert(0) += 1;
    }

    let repetidas = frecuencias.values().filter(|&&c| c > 1).count();
    println!("Cantidad de palabras que se repiten: {}", repetidas);
}
