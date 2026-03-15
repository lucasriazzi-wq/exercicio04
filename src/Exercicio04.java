// Nome: Lucas Riazzi Silva Oliveira
// Matrícula: 1261944618

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args)  {
        
        Scanner entrada = new Scanner(System.in);

        
        double valorSalario;

        System.out.println("Programa para calcular o reajuste de salario");
        System.out.println();
        
        System.out.print("Digite o seu salário: ");
        valorSalario = entrada.nextDouble();
        System.out.println();

        double novoSalario = valorSalario * 1.07;

        System.out.println("O valor do salário com reajuste é: R$ " + novoSalario );

        entrada.close();

    }
}