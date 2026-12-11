package com.github.youssfbr.estudos.condicionais;

import java.util.Scanner;

public class Condicional {
    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe o seu nome: ");
        String nome = scanner.next();
        System.out.println("Informe a sua idade: ");
        int idade = scanner.nextInt();

        if (idade >= 18) {
            System.out.println("Olá " + nome + ", você é maior de idade.");
        } else {
            System.out.println("Olá " + nome + ", você é menor de idade.");
        }

    }
}
