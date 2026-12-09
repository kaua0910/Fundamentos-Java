package exerciciosFundamentaisdejava.condiçoes_simples;

import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        var nome = input.nextLine();
        System.out.print("Digite sua idade: ");
        var idade = input.nextInt();

        if (nome.isEmpty() || idade < 18) {
            System.out.println("vc n possui um dos requisitos! ");

        }
        else{
            System.out.println("pode entrar, vc atende tds os requisitos! ");
        }
    }

}
