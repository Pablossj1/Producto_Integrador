//! Problema 85: Almacene 9 números en una matriz de 3x3 y obtenga los números ordenados.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n = [[0i32; 3]; 3];
    let mut o = [0i32; 9];
    for i in 0..3 {
        for j in 0..3 {
            n[i][j] = read_line(&format!("Numero ({},{}): ", i, j)).parse().unwrap_or(0);
        }
    }
    let mut x = 0;
    for i in 0..3 {
        for j in 0..3 {
            o[x] = n[i][j];
            x += 1;
        }
    }
    let ls = o.len() - 1;
    for _ in 0..ls {
        for j in 0..ls {
            if o[j] > o[j + 1] {
                let tmp = o[j + 1];
                o[j + 1] = o[j];
                o[j] = tmp;
            }
        }
    }
    x = 0;
    for i in 0..3 {
        for j in 0..3 {
            n[i][j] = o[x];
            x += 1;
        }
    }
    println!();
    println!("Ordenado");
    for i in 0..3 {
        for j in 0..3 {
            println!("Numero ({},{}): {}", i, j, n[i][j]);
        }
    }
}
