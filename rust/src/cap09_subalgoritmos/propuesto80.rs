//! Propuesto 80: Multiplicación de dos matrices 2x2 usando una función

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn multiplicar_matrices(a: &[[f64; 2]; 2], b: &[[f64; 2]; 2]) -> [[f64; 2]; 2] {
    let mut c = [[0.0; 2]; 2];
    for i in 0..2 {
        for j in 0..2 {
            c[i][j] = a[i][0] * b[0][j] + a[i][1] * b[1][j];
        }
    }
    c
}

pub fn main() {
    let mut a = [[0.0; 2]; 2];
    let mut b = [[0.0; 2]; 2];

    println!("Ingrese los elementos de la matriz A (2x2):");
    for i in 0..2 {
        for j in 0..2 {
            a[i][j] = read_line(&format!("A[{}][{}]: ", i, j)).parse().unwrap_or(0.0);
        }
    }

    println!("Ingrese los elementos de la matriz B (2x2):");
    for i in 0..2 {
        for j in 0..2 {
            b[i][j] = read_line(&format!("B[{}][{}]: ", i, j)).parse().unwrap_or(0.0);
        }
    }

    let c = multiplicar_matrices(&a, &b);
    println!("Matriz resultante C = A * B:");
    for i in 0..2 {
        println!("{:.2}\t{:.2}", c[i][0], c[i][1]);
    }
}
