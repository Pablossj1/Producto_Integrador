//! Problema 48: Dados 2 números, diga si son amigos (Mientras).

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

    let mut s1 = 0;
    let mut i = 1;
    while i <= n1 / 2 {
        if n1 % i == 0 {
            s1 += i;
        }
        i += 1;
    }

    let mut s2 = 0;
    i = 1;
    while i <= n2 / 2 {
        if n2 % i == 0 {
            s2 += i;
        }
        i += 1;
    }

    let r = if n1 == s2 && n2 == s1 {
        "SON AMIGOS"
    } else {
        "NO SON AMIGOS"
    };
    println!("\nResultado: {}", r);
}
