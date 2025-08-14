package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número que você quer ver a tabuada: ");

        int numero = scanner.nextInt();
        int quantidadeTabuada = 10;

        for(int i = 1; i <= quantidadeTabuada; i++){
            System.out.println(i + " x " + numero + " = " + (numero * i));
        }

        scanner.close();
    }
}