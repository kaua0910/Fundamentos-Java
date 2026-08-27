package Aula1;

import java.util.Scanner;

public class Usuarios {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);



        var male = new Caracteries("Kaua", 10);

        var female = new Caracteries("Maria", 12);




        System.out.println("female nome: " + female.getNome() + "\nidade é: " + female.getIdade());
        System.out.println("male nome: " + male.getNome() + "\nidade é: "+male.getIdade());



    }
}
