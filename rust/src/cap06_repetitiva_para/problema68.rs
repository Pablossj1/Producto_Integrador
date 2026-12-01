//! Problema 68: Determine si un número es primo (Para).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut flag = true;
    for i in 2..=(n / 2) {
        if n % i == 0 {
            flag = false;
            break;
        }
    }
    let r = if flag && n > 1 {
        "ES PRIMO"
    } else {
        "NO ES PRIMO"
    };
    println!("\nRespuesta: {}", r);
}
