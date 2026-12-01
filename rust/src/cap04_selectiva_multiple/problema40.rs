//! Problema 40: Convierta a números romanos, números menores a 4000.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut r = String::new();
    if n <= 3999 {
        let u = n % 10;
        n /= 10;
        let d = n % 10;
        n /= 10;
        let c = n % 10;
        n /= 10;
        let m = n % 10;

        r.push_str(match m {
            1 => "M",
            2 => "MM",
            3 => "MMM",
            _ => "",
        });
        r.push_str(match c {
            1 => "C",
            2 => "CC",
            3 => "CCC",
            4 => "CD",
            5 => "D",
            6 => "DC",
            7 => "DCC",
            8 => "DCCC",
            9 => "CM",
            _ => "",
        });
        r.push_str(match d {
            1 => "X",
            2 => "XX",
            3 => "XXX",
            4 => "XL",
            5 => "L",
            6 => "LX",
            7 => "LXX",
            8 => "LXXX",
            9 => "XC",
            _ => "",
        });
        r.push_str(match u {
            1 => "I",
            2 => "II",
            3 => "III",
            4 => "IV",
            5 => "V",
            6 => "VI",
            7 => "VII",
            8 => "VIII",
            9 => "IX",
            _ => "",
        });
    }
    println!("\nRomano: {}", r);
}
