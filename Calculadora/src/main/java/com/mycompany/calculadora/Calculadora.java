/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadora;

public class Calculadora {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("Resultado de 2 + 3 = " + calc.sumar(2, 3));
        System.out.println("Resultado de 10 - 4 = " + calc.restar(10, 4));
        System.out.println("Resultado de 5 * 6 = " + calc.multiplicar(5, 6));
        System.out.println("Resultado de 8 / 2 = " + calc.dividir(8, 2));
    }

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("No se puede dividir entre cero");
        return a / b;
    }
}

