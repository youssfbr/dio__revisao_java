package com.github.youssfbr.estudos.repeticoes;

/**
 * Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao07 {
    public static void main(String[] args) {

        // Forma de pegar os numeros pares de 20 a 0, usando o incremento de 2 em 2.
        for (var i = 20; i >= 0; i-=2) {
            System.out.println("valor de i: " + i);
        }
    }
}
