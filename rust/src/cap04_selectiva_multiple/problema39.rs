//! Problema 39: Dada una fecha válida, halle la fecha del siguiente día.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut d: i32 = read_line("Dia: ").parse().unwrap_or(0);
    let mut m: i32 = read_line("Mes: ").parse().unwrap_or(0);
    let mut a: i32 = read_line("Año: ").parse().unwrap_or(0);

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
        _ => 30,
    };

    d += 1;
    if d > dmax {
        d = 1;
        m += 1;
        if m == 13 {
            m = 1;
            a += 1;
        }
    }

    println!("\nDia: {}", d);
    println!("Mes: {}", m);
    println!("Año: {}", a);
}
