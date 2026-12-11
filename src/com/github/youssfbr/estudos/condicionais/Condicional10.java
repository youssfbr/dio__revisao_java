package com.github.youssfbr.estudos.condicionais;

import java.util.Scanner;

public class Condicional10 {

    /**
     * Operador switch: permite verificar múltiplas condições,
     * executando o bloco de código correspondente à primeira condição verdadeira encontrada.
     * Se nenhuma das condições for verdadeira, o bloco default será executado.
     */

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe um numero de 1 até 7: ");
        int option = scanner.nextInt();
        var message = switch (option) {
            case 1, 7 -> {
                var day = option == 1 ? "Domingo" : "Sábado";
                yield String.format("Hoje é %s, aproveite o seu dia de descanso!", day);
            }
            case 2 -> "Segunda-feira";
            case 3 -> "Terça-feira";
            case 4 -> "Quarta-feira";
            case 5 -> "Quinta-feira";
            case 6 -> "Sexta-feira";
            default -> "Opção inválida!";
        };
        System.out.println(message);

        System.out.println("Fim de execução do programa.");
    }
}
