package com.github.youssfbr.estudos.repeticoes;

import java.util.Scanner;

/**
 * while: Estrutura de repetição: permite executar um bloco de código várias vezes, enquanto uma condição for verdadeira.
 * A estrutura while verifica a condição antes de executar o bloco de código.
 */

public class Repeticao09 {
    public static void main(String[] args) {

        var  scanner = new Scanner(System.in);
        var name = "";

        while (!name.equalsIgnoreCase("exit")) {
            System.out.print("Digite seu nome (ou digite 'exit' para sair): ");
            name = scanner.nextLine();
            System.out.println("Olá, " + name + "!");
        }
    }
}
