package exercicios;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("escreva um numero: ");
        int numero = input.nextInt();

        System.out.println("escreva um numero maior q o passado: ");
        int numero2 = input.nextInt();



        while(numero2<=numero){
            System.out.println("escreva outro numero maior: ");
            numero2 = input.nextInt();

        }
        input.nextLine();
        System.out.println("escolha entre\n" + "1-par" + "\n2-impar");
        var option = input.nextLine();


        for (int i = numero2;i >= numero;i--){

            if (option.equals("1") && i % 2 == 0){

                System.out.println(i);
            }
            else if (option.equals("2") && i % 2 != 0){

                System.out.println(i);

            }


        }

    }
}
//escreva um codigo que o usuario entre com um primeiro numero, um segundo numero maior que
// o primeiro e escolha enre a opçao par ou imapra, com isso o codigo deve informar
//todos os numeros pares ou impares (de acordo com a escolha inicial)
//no intervalo de numeros inform ado, incluindo os numeros informados e em ordem decresente.