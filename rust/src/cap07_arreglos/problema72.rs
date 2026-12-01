//! Problema 72: Dados 5 números, obtener el número mayor.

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
    let mut m = n[0];
    for i in 0..5 {
        if n[i] > m {
            m = n[i];
        }
    }
    println!();
    println!("Mayor: {}", m);
}
