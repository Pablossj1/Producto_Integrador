//! Propuesto 59: Cree una matriz A de 2x2, otra B de 2x2 y obtenga una matriz C = A * B (multiplicación matricial).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a = [[0.0f64; 2]; 2];
    let mut b = [[0.0f64; 2]; 2];
    let mut c = [[0.0f64; 2]; 2];
    println!("Ingrese matriz A (2x2):");
    for i in 0..2 {
        for j in 0..2 {
            a[i][j] = read_line(&format!("A[{}][{}]: ", i, j))
                .parse()
                .unwrap_or(0.0);
        }
    }
    println!("Ingrese matriz B (2x2):");
    for i in 0..2 {
        for j in 0..2 {
            b[i][j] = read_line(&format!("B[{}][{}]: ", i, j))
                .parse()
                .unwrap_or(0.0);
        }
    }
    for i in 0..2 {
        for j in 0..2 {
            c[i][j] = 0.0;
            for k in 0..2 {
                c[i][j] += a[i][k] * b[k][j];
            }
        }
    }
    println!("\nMatriz C = A * B:");
    for i in 0..2 {
        for j in 0..2 {
            print!("{:8.2} ", c[i][j]);
        }
        println!();
    }
}
