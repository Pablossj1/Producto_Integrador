//! Problema 73: Dados 5 números y un divisor, determinar cuantos números múltiplos hay del divisor en los 5 números ingresados.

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
    let d: i32 = read_line("Divisor: ").parse().unwrap_or(1);
    let mut c = 0;
    for i in 0..5 {
        if n[i] % d == 0 {
            c += 1;
        }
    }
    println!();
    println!("Cantidad: {}", c);
}
