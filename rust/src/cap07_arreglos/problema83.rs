//! Problema 83: Ingrese 6 números en una matriz de 3x2 y obtenga el numero mayor ingresado.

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
    let mut m = n[0][0];
    for i in 0..3 {
        for j in 0..2 {
            if n[i][j] > m {
                m = n[i][j];
            }
        }
    }
    println!();
    println!("Mayor: {}", m);
}
