//! Problema 71: Dados 5 números, obtener la suma.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n = [0i32; 5];
    for i in 0..5 {
        n[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let mut s = 0;
    for i in 0..5 {
        s += n[i];
    }
    println!();
    println!("Suma: {}", s);
}
