package com.github.youssfbr.estudos.repeticoes;

/**
 * Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao05 {
    public static void main(String[] args) {

        // Forma de pegar os numeros pares de 2 a 10, usando o incremento de 2 em 2.
        for (var i = 2; i <= 10; i+=2) {
            System.out.println("valor de i: " + i);
        }
    }
}
