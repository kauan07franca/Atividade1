package com.mycompany.atividade1;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int n=0,media = 0;
        
        for(int i=1;i<4;i++){
            System.out.println("Digite a "+i+"° nota:");
            n += entrada.nextInt();
        }
        media = n/3;
        
        System.out.println("A média Aritmética é de: "+media);
    }
}
