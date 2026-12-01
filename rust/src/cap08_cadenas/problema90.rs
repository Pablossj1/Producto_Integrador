//! Problema 90: Dado un carácter, determine si es una letra, número o símbolo.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let s = read_line("Caracter: ");
    let c = s.chars().next().unwrap_or(' ').to_ascii_uppercase();
    let a = c as u32;
    let r = if (48..=57).contains(&a) {
        "ES NUMERO"
    } else if (65..=90).contains(&a) {
        "ES LETRA"
    } else {
        "ES SIMBOLO"
    };
    println!();
    println!("Resultado: {}", r);
}
