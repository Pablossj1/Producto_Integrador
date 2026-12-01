//! Problema 95: Dada una frase, devuelva los espacios en blanco de la frase con *.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let f1 = read_line("Frase: ");
    let f2: String = f1.chars().map(|c| if c == ' ' { '*' } else { c }).collect();
    println!();
    println!("Frase encriptada: {}", f2);
}
