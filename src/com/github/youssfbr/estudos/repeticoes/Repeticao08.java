package com.github.youssfbr.estudos.repeticoes;

/**
 * Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao08 {
    public static void main(String[] args) {

        /* Forma de pegar os numeros impares de 1 a 9, usando o incremento de 2 em 2.

        valor de i: 1
        valor de i: 3
        valor de i: 5
        valor de i: 7
        valor de i: 9
        */

        for (var i = 0; i <= 10; i++) {

            if (i % 2 == 0) continue;

            System.out.println("valor de i: " + i);
        }
    }
}
