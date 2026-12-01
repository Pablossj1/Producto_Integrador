//! Problema 100: Crear un algoritmo para hallar el factorial de un número. Cree una función para resolver el problema.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn factorial(num: i32) -> i32 {
    let mut f = 1;
    for i in 1..=num {
        f *= i;
    }
    f
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let f = factorial(n);
    println!();
    println!("Factorial: {}", f);
}
