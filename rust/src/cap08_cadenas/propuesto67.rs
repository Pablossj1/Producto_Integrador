//! Propuesto 67: Contar cuántas palabras palíndromos hay en una frase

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
    let mut contador = 0;

    for p in frase.split_whitespace() {
        let limpia = p.to_lowercase();
        let inv: String = limpia.chars().rev().collect();
        if limpia == inv {
            contador += 1;
        }
    }

    println!("Cantidad de palabras palíndromos: {}", contador);
}
