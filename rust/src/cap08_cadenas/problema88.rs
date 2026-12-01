//! Problema 88: Dado un carácter devolver su código ASCII.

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
    let c = s.chars().next().unwrap_or(' ');
    let a = c as u32;
    println!();
    println!("ASCII: {}", a);
}
