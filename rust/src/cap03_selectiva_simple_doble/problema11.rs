//! Problema 11: Dados dos números enteros diferentes, devolver el número mayor.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n1: i32 = read_line("Numero 1: ").parse().unwrap_or(0);
    let n2: i32 = read_line("Numero 2: ").parse().unwrap_or(0);
    let mut m = 0;
    if n1 > n2 {
        m = n1;
    }
    if n2 > n1 {
        m = n2;
    }
    println!("\nMayor: {}", m);
}
