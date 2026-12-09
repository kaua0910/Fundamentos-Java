package condiçoes_if;

import java.util.Scanner;

public class execicio2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();
        input.nextLine();
        System.out.println("vc é estudante? (s/n)");
        var estudante = input.nextLine().equalsIgnoreCase("s");

        if (idade >= 18 && estudante){
            System.out.printf("%s, vc é maior de idade e estudante", nome);
        }
        else if (idade <= 17 && estudante){
            System.out.printf("%s, vc é menor de idade, mas é estudante", nome);
        }
        else if (idade >= 18 && !estudante){
            System.out.printf("%s, vc é maior de idade, mas n é estudante", nome);
        }
        else {
            System.out.println("vc nao possui nenhum dos caracteres");
        }



    }
}
