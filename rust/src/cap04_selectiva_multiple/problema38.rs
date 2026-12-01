//! Problema 38: Dado día, mes y año, determine si es una fecha correcta (considerar bisiestos).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let d: i32 = read_line("Dia: ").parse().unwrap_or(0);
    let m: i32 = read_line("Mes: ").parse().unwrap_or(0);
    let a: i32 = read_line("Año: ").parse().unwrap_or(0);

    let dmax = match m {
        1 | 3 | 5 | 7 | 8 | 10 | 12 => 31,
        4 | 6 | 9 | 11 => 30,
        2 => {
            if a % 4 == 0 && (a % 100 != 0 || a % 400 == 0) {
                29
            } else {
                28
            }
        }
        _ => 0,
    };

    let r = if d > 0 && d <= dmax && m > 0 && m < 13 && a > 0 {
        "CORRECTO"
    } else {
        "INCORRECTO"
    };
    println!("\nRespuesta: {}", r);
}
