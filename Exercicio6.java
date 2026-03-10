package com.mycompany.atividade1;

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double salario_base=0, novoSalario=0, gratificação=0, imposto=0;
        
        System.out.println("Digite o sálario recebido: ");
        salario_base = entrada.nextDouble();
        
        gratificação = salario_base * 5/100;
        imposto = salario_base * 7/100;
        novoSalario = salario_base + gratificação - imposto;
        
        System.out.println("O novo salário calculado é de: "+ novoSalario);
        System.out.println("A gratificação é de: "+ gratificação);
        System.out.println("O Imposto é de: "+ imposto);
    }
}
