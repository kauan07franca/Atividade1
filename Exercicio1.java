package com.mycompany.atividade1;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int soma = 0;
        
        for(int i=1;i<5;i++){
            System.out.println("Digite o "+i+"° número:");
            soma += entrada.nextInt();
        }
        System.out.println("A soma dos Números é de: "+soma);
    }
}
