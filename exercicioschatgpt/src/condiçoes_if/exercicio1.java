package condiçoes_if;

import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        var  nome = input.nextLine();
        System.out.println("Digite sua idade: ");
        var idade = input.nextInt();

        var PodeVotar = idade > 16;
        if (PodeVotar){
            System.out.print("vcc pode votar: ");
        }
        else{
            System.out.print("vc nao pode votar");
        }

    }
}
