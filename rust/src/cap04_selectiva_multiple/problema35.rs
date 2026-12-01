//! Problema 35: Dado el número de mes y año, determinar nombre de mes y cantidad de días.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let m: i32 = read_line("Mes: ").parse().unwrap_or(0);
    let a: i32 = read_line("Año: ").parse().unwrap_or(0);

    let (d, ml) = match m {
        1 => (31, "ENERO"),
        2 => {
            let es_bisiesto = a % 4 == 0 && (a % 100 != 0 || a % 400 == 0);
            (if es_bisiesto { 29 } else { 28 }, "FEBRERO")
        }
        3 => (31, "MARZO"),
        4 => (30, "ABRIL"),
        5 => (31, "MAYO"),
        6 => (30, "JUNIO"),
        7 => (31, "JULIO"),
        8 => (31, "AGOSTO"),
        9 => (30, "SEPTIEMBRE"),
        10 => (31, "OCTUBRE"),
        11 => (30, "NOVIEMBRE"),
        12 => (31, "DICIEMBRE"),
        _ => (0, ""),
    };
    println!("\nMes: {}", ml);
    println!("Dias: {}", d);
}
