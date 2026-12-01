//! Problema 54: Dado un número y su base, determine si el número pertenece a la base ingresada (Mientras).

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
    let b: i32 = read_line("Base: ").parse().unwrap_or(0);
    let mut flag = true;
    let mut temp = n;
    while temp > 0 {
        let d = temp % 10;
        temp /= 10;
        if d >= b {
            flag = false;
            break;
        }
    }
    let r = if flag {
        "BASE CORRECTA"
    } else {
        "BASE INCORRECTA"
    };
    println!("\nResultado: {}", r);
}
