//! Problema 98: Determinar si un número entero es par o impar. Cree un procedimiento para resolver el problema.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn par_impar(num: i32, res: &mut String) {
    if num % 2 == 0 {
        *res = "PAR".to_string();
    } else {
        *res = "IMPAR".to_string();
    }
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut r = String::new();
    par_impar(n, &mut r);
    println!();
    println!("Resultado: {}", r);
}
