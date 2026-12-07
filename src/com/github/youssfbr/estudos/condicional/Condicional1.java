package com.github.youssfbr.estudos.condicional;

import java.io.PrintStream;
import java.util.Scanner;

public class Condicional1 {
    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in).useDelimiter("\n");
        System.out.println("Informe o seu nome: ");
        String nome = scanner.next();
        System.out.println("Informe a sua idade: ");
        int idade = scanner.nextInt();

        if (idade >= 18) {
            final PrintStream printf = System.out.printf("Olá %s! Você tem %d anos de idade e você pode dirigir. \n" , nome , idade);
        }

        System.out.println("Fim de execução do programa.");
    }
}
