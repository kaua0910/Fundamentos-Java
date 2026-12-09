package exerciciosFundamentaisdejava.Strings_e_comparação;

import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        var nome = input.nextLine();

        if (nome.isEmpty()){
            System.out.println("nome invalido");

        }
        else{
            System.out.println("nome valido: " + nome);
        }

    }
}
