//! Problema 84: Ingrese 6 números en una matriz de 3x2 y ordene los números de cada columna.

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
    let ls = 2;
    for _ in 0..ls {
        for j in 0..ls {
            if n[j][0] > n[j + 1][0] {
                let tmp = n[j][0];
                n[j][0] = n[j + 1][0];
                n[j + 1][0] = tmp;
            }
            if n[j][1] > n[j + 1][1] {
                let tmp = n[j][1];
                n[j][1] = n[j + 1][1];
                n[j + 1][1] = tmp;
            }
        }
    }
    println!();
    println!("Ordenado por columnas");
    for i in 0..3 {
        for j in 0..2 {
            println!("Numero ({},{}): {}", i, j, n[i][j]);
        }
    }
}
