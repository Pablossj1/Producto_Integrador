//! Problema 89: Al ingresar una letra determine si es una vocal.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let s = read_line("Letra: ");
    let l = s.chars().next().unwrap_or(' ').to_ascii_uppercase();
    let r = match l {
        'A' | 'E' | 'I' | 'O' | 'U' => "ES VOCAL",
        _ => "NO ES VOCAL",
    };
    println!();
    println!("Respuesta: {}", r);
}
