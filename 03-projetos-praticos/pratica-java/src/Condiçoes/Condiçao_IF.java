package Condiçoes;

import java.util.Scanner;

public class Condiçao_IF {

//    public static void elvis(String[] args){
//
//
//
//    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        var  nome = input.nextLine();
        System.out.print("Digite sua idade: ");
        var idade = input.nextInt();
        System.out.print("voce é emancipado? (s/n)" );
        var isEmancipad = input.next().equalsIgnoreCase("s");

        var canDrive = (idade >= 18) || (idade >=16 && isEmancipad);
        var menssage = canDrive ?
                nome + ", vc pode dirigir \n":
                nome + ", vc n pode dirigir \n";

        System.out.print(menssage);




    }

//        Scanner input = new Scanner(System.in);
//        System.out.print("Digite seu nome: ");
//        var  nome = input.nextLine();
//        System.out.print("Digite sua idade: ");
//        var idade = input.nextInt();
//        System.out.print("voce é emancipado? (s/n)" );
//        var isEmancipad = input.next().equalsIgnoreCase("s");
//
//    if(idade >= 18){
//            System.out.println("Bem vindo!!");
//            System.out.printf("%s, vc tem %s anos, e pode dirigir ", nome, idade);
//
//        }
//    else if(idade >=16 && isEmancipad){
//
//        System.out.println("Bem vindo!!");
//        System.out.printf("%s, vc tem %s anos, e pode dirigir", nome, idade);
//    }
//    else{
//        System.out.printf("%s, vc nao pode dirigir, pois nao possui algum dos requisitos", nome);
//    }

}
