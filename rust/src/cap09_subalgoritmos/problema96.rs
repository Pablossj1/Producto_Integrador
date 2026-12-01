//! Problema 96: Dados dos números enteros, hallar la suma. Cree una función para resolver el problema.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn sumar(num1: i32, num2: i32) -> i32 {
    num1 + num2
}

pub fn main() {
    let n1: i32 = read_line("Numero 1: ").parse().unwrap_or(0);
    let n2: i32 = read_line("Numero 2: ").parse().unwrap_or(0);
    let s = sumar(n1, n2);
    println!();
    println!("Suma: {}", s);
}
