package com.github.youssfbr.estudos.repeticoes;

import java.util.Scanner;

/**
 * Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao03 {
    public static void main(String[] args) {

        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");

        /**
         *Podemos declarar a variável de controle fora do laço, e apenas inicializá-la dentro do laço.
         * mas nao é uma boa prática, pois a variável de controle deve ser declarada e inicializada dentro do laço,
         * para evitar problemas de escopo e garantir que a variável seja reinicializada a cada iteração.
        * */
        int ii = 2;
        for (;ii < 10; ii++) {
            System.out.println("valor de ii: " + ii);
        }
    }
}
