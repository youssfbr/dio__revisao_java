package com.github.youssfbr.estudos.repeticoes;

import java.util.Scanner;

/**
 * Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao02 {
    public static void main(String[] args) {

        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");

        for (;;) {

            System.out.println("Informe um nome: e para sair digite 'exit'");

            String name = scanner.next();

            if (name.equalsIgnoreCase("exit")) {
                System.out.println("Encerrando o programa.");
                break;
            }

            System.out.println("Nome informado: " + name);
        }

    }
}
