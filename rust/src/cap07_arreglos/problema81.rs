//! Problema 81: Busque un número dentro de una matriz de 4x3, determine la posición y si existe o no el número buscado, use el método de búsqueda secuencial.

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
        for j in 0..3 {
            n[i][j] = read_line(&format!("Numero ({},{}): ", i, j)).parse().unwrap_or(0);
        }
    }
    let nb: i32 = read_line("Numero a buscar: ").parse().unwrap_or(0);
    let mut r = "NO EXISTE";
    let mut p1 = -1;
    let mut p2 = -1;
    for i in 0..4 {
        for j in 0..3 {
            if n[i][j] == nb {
                r = "SI EXISTE";
                p1 = i as i32;
                p2 = j as i32;
                break;
            }
        }
        if r == "SI EXISTE" {
            break;
        }
    }
    println!();
    println!("Respuesta: {}", r);
    println!("Posicion 1era Dim.: {}", p1);
    println!("Posicion 2da Dim.: {}", p2);
}
