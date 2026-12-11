package com.github.youssfbr.estudos.repeticoes;

/**
 * Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao04 {
    public static void main(String[] args) {

        /**
         *A forma mais comum é usar uma variável de controle, que é inicializada antes do laço e incrementada a cada iteração.
         * Unic e exclusivamente pro for, a variável de controle deve ser declarada e inicializada dentro do laço,
         * para evitar problemas de escopo e garantir que a variável seja reinicializada a cada iteração.
        **/

        // Forma mais comum de usar, mas podemos usar de outras formas, como por exemplo, declarar
        // a variável de controle fora do laço, e apenas inicializá-la dentro do laço.
        for (var i = 1; i <= 10; i++) {
            System.out.println("valor de i: " + i);
        }
    }
}
