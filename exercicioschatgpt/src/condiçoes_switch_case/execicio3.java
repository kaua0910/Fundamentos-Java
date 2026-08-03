package condiçoes_switch_case;

import java.util.Scanner;

public class execicio3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

            System.out.print("Digite um numero: ");
                var numero1 = input.nextInt();
            System.out.print("Digite um numero: ");
                var numero2 = input.nextInt();
            System.out.print("escolha a operaçao: ");
                var opcao = input.nextInt();

                int resultado;

        switch (opcao) {

            case 1 -> {
                resultado = numero1+numero2;
                System.out.println("resultado é " + resultado);
            }
            case 2 -> {
                resultado = numero1-numero2;
                System.out.println("resultado é " + resultado);
            }
            case 3 -> {
                resultado = numero1*numero2;
                System.out.println("resultado é " + resultado);
            }
            case 4 -> {
                resultado = numero1/numero2;
                System.out.println("resultado é " + resultado);
            }

            default -> {
                System.out.println("erro");
            }
        }



    }
}
