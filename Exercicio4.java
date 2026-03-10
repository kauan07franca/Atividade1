package com.mycompany.atividade1;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double salario=0, novoSalario=0;
        
        System.out.println("Digite o sálario recebido: ");
        salario = entrada.nextDouble();
        novoSalario = salario + (salario * 25/100);
        
        System.out.println("O novo salário calculado é de: "+ novoSalario);
    }
}
