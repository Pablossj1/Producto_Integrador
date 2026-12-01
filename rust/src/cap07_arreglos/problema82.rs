//! Problema 82: Dado la matriz A de 2x2, la matriz B de 2x2; obtenga la suma de dichas matriz.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a = [[0i32; 2]; 2];
    let mut b = [[0i32; 2]; 2];
    let mut c = [[0i32; 2]; 2];
    println!("Arreglos A:");
    println!("===========");
    for i in 0..2 {
        for j in 0..2 {
            a[i][j] = read_line(&format!("Numero ({},{}): ", i, j)).parse().unwrap_or(0);
        }
    }
    println!();
    println!("Arreglos B:");
    println!("===========");
    for i in 0..2 {
        for j in 0..2 {
            b[i][j] = read_line(&format!("Numero ({},{}): ", i, j)).parse().unwrap_or(0);
        }
    }
    for i in 0..2 {
        for j in 0..2 {
            c[i][j] = a[i][j] + b[i][j];
        }
    }
    println!();
    println!("Arreglos C:");
    println!("===========");
    for i in 0..2 {
        for j in 0..2 {
            println!("Numero ({},{}): {}", i, j, c[i][j]);
        }
    }
}
