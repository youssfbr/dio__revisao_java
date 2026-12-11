package com.github.youssfbr.estudos.condicionais;

import java.util.Scanner;

public class Condicional8 {

    /**
     * Operador switch: permite verificar múltiplas condições,
     * executando o bloco de código correspondente à primeira condição verdadeira encontrada.
     * Se nenhuma das condições for verdadeira, o bloco default será executado.
     */

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe um numero de 1 até 7: ");
        String option = scanner.next();
        switch (option) {
            case "1":
            case "7":
                System.out.println("Fim de semana uhulll \\o/");
                break;
            case "2":
                System.out.println("Segunda-feira");
                break;
            case "3":
                System.out.println("Terça-feira");
                break;
            case "4":
                System.out.println("Quarta-feira");
                break;
            case "5":
                System.out.println("Quinta-feira");
                break;
            case "6":
                System.out.println("Sexta-feira");
                break;
            default:
                System.out.println("Opção inválida!");
        }

        System.out.println("Fim de execução do programa.");
    }
}
