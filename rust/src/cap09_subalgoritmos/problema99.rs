//! Problema 99: Dado un número, determinar cuántos dígitos tiene. Cree una función para resolver el problema.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn cantidad_digitos(mut num: i32) -> i32 {
    let mut c = 0;
    while num > 0 {
        num /= 10;
        c += 1;
    }
    c
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let c = cantidad_digitos(n);
    println!();
    println!("Cant. Digitos: {}", c);
}
