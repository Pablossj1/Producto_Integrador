//! Problema 80: Almacene en una matriz de 3x2, 6 números y obtenga la cantidad de pares e impares.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n = [[0i32; 2]; 3];
    for i in 0..3 {
        for j in 0..2 {
            n[i][j] = read_line(&format!("Numero ({},{}): ", i, j)).parse().unwrap_or(0);
        }
    }
    let mut cp = 0;
    let mut ci = 0;
    for i in 0..3 {
        for j in 0..2 {
            if n[i][j] % 2 == 0 {
                cp += 1;
            } else {
                ci += 1;
            }
        }
    }
    println!();
    println!("Cant. Pares: {}", cp);
    println!("Cant. Impares: {}", ci);
}
