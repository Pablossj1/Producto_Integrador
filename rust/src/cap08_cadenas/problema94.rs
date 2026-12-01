//! Problema 94: Dada una frase, devolver la frase sin espacio en blancos.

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
    let f2: String = f1.chars().filter(|c| *c != ' ').collect();
    println!();
    println!("Frase sin espacios: {}", f2);
}
