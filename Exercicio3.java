package com.mycompany.atividade1;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        double nota=0, peso=0,media = 0;
        double SomaPeso=0,SomaNota=0;
        for(int i=1;i<4;i++){
            System.out.println("Digite a "+i+"° nota:");
            nota = entrada.nextDouble();
            System.out.println("Digite a "+i+"° peso:");
            peso = entrada.nextDouble();
            SomaPeso += peso;
            SomaNota += (nota*peso);
        }
        media = SomaNota/SomaPeso;
        
        System.out.println("A média Aritmética é de: "+media);
    }
    
}
