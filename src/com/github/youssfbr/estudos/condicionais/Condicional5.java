package com.github.youssfbr.estudos.condicionais;

import java.util.Scanner;

public class Condicional5 {

    /**
     * Operador else Operador ||: permite verificar múltiplas condições,
     * executando o bloco de código correspondente à primeira condição verdadeira encontrada.
     * Se nenhuma das condições for verdadeira, o bloco else será executado.
     */

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe o seu nome: ");
        String nome = scanner.next();
        System.out.println("Informe a sua idade: ");
        int idade = scanner.nextInt();
        System.out.println("Você é emancipado? (S/N) ");
        var isEmancipado = scanner.next().equalsIgnoreCase("s");

        boolean podeDirigir = (idade >= 18) || (idade >= 16 && isEmancipado);
        String message = String.format(
                "Olá %s! Você tem %d anos de idade e você %s dirigir.%n",
                nome,
                idade,
                podeDirigir ? "pode" : "não pode");

        // Mais Simples
        var msgSimples = podeDirigir ?
                "Você pode dirigir." :
                "Você não pode dirigir.";

        System.out.println(message);
        System.out.println(msgSimples);
        System.out.println("Fim de execução do programa.");
    }
}
