package com.github.youssfbr.estudos.repeticoes;

import java.util.Scanner;

/**
 * while: Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao13 {
    public static void main(String[] args) {

        final Scanner scanner = new Scanner(System.in);
        var name = "";

        // do while: Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
        do {
            System.out.print("Digite seu nome (ou 'exit' para sair): ");
            name = scanner.next();

           // if () break;

            System.out.println("Olá, " + name + "!");

        } while (name.equalsIgnoreCase("exit") == false); // while (name.equalsIgnoreCase("exit") == false) é a mesma coisa que while (!name.equalsIgnoreCase("exit"))
    }
}
