package exerciciosFundamentaisdejava.Arrays_for;

import java.util.Arrays;
import java.util.Scanner;

public class exercicio8 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] nomes = new String[5];

        nomes[0] = "Pedro";
        nomes[1] = "Maria";
        nomes[2] = "João";
        nomes[3] = "Paulo";
        nomes[4] = "Kauan";

        System.out.println("Digite um nome: ");
        String nome = input.nextLine();


        boolean encontrado = false;
        for (int i = 0; i < nomes.length; i++){

            if (nome.equalsIgnoreCase(String.valueOf(nomes[i]))){
                System.out.println("usuario encontrado: " + nome + " seja bem vindo!!" + "vc esta na posiçao" + ": "+ i);

                encontrado = true;
                break;
            }

        }



        if (encontrado == false){
            System.out.println("o usuario n foi encontrado");
        }



    }
}
