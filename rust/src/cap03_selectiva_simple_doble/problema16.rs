//! Problema 16: Dados tres números enteros, devolver el número mayor.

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
    let n3: i32 = read_line("Numero 3: ").parse().unwrap_or(0);
    let m = if n1 > n2 {
        if n1 > n3 { n1 } else { n3 }
    } else {
        if n2 > n3 { n2 } else { n3 }
    };
    println!("\nMayor: {}", m);
}
