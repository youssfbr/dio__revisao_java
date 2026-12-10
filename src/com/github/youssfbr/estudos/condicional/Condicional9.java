package com.github.youssfbr.estudos.condicional;

import java.util.Scanner;

public class Condicional9 {

    /**
     * Operador switch: permite verificar múltiplas condições,
     * executando o bloco de código correspondente à primeira condição verdadeira encontrada.
     * Se nenhuma das condições for verdadeira, o bloco default será executado.
     */

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe um numero de 1 até 7: ");
        int option = scanner.nextInt();
        switch (option) {
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda-feira");
            case 3 -> System.out.println("Terça-feira");
            case 4 -> System.out.println("Quarta-feira");
            case 5 -> System.out.println("Quinta-feira");
            case 6 -> System.out.println("Sexta-feira");
            case 7 -> System.out.println("Sábado");
            default -> System.out.println("Opção inválida!");
        }

        System.out.println("Fim de execução do programa.");
    }
}
