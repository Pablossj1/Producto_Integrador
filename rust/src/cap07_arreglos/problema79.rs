//! Problema 79: Ingrese 12 números en un arreglo bidimensional (matriz) de 4x3, y obtenga la suma de cada columna.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n = [[0i32; 3]; 4];
    for i in 0..4 {
        for j in 0..2 + 1 {
            n[i][j] = read_line(&format!("Numero ({},{}): ", i, j)).parse().unwrap_or(0);
        }
    }
    let mut s0 = 0;
    let mut s1 = 0;
    let mut s2 = 0;
    for i in 0..4 {
        s0 += n[i][0];
        s1 += n[i][1];
        s2 += n[i][2];
    }
    println!();
    println!("Suma Col. 0: {}", s0);
    println!("Suma Col. 1: {}", s1);
    println!("Suma Col. 2: {}", s2);
}
