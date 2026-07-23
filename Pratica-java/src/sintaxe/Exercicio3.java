package sintaxe;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();

        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();

        input.nextLine();
        System.out.println("Digite seu nome: ");
        String nome2 = input.nextLine();

        System.out.println("Digite sua idade: ");
        int idade2 = input.nextInt();

        int diferenca = Math.abs(idade - idade2);

        System.out.println("A diferença de idade entre " + nome + " e " + nome2 + " é de " + diferenca + " anos.");

        input.close();

    }
}
