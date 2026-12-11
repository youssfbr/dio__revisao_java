package com.github.youssfbr.estudos.condicionais;

import java.util.Scanner;

public class Condicional2 {

    /**
     * else if: permite verificar múltiplas condições, executando o bloco de código correspondente à primeira condição verdadeira encontrada. Se nenhuma das condições for verdadeira, o bloco else será executado.
     */

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe o seu nome: ");
        String nome = scanner.next();
        System.out.println("Informe a sua idade: ");
        int idade = scanner.nextInt();
        System.out.println("Você é emancipado? (S/N) ");
        var isEmaancipado = scanner.next().equalsIgnoreCase("s");

        if (idade >= 18) {
            System.out.printf("Olá %s! Você tem %d anos de idade e você pode dirigir. \n" , nome , idade);
        } else if (idade >= 16 && isEmaancipado) {
            System.out.printf("Olá %s! Você tem %d anos de idade e você pode dirigir com algumas restrições. \n" , nome , idade);
        } else {
            System.out.printf("Olá %s! Você tem %d anos de idade e você não pode dirigir. \n" , nome , idade);
        }

        System.out.println("Fim de execução do programa.");
    }
}
