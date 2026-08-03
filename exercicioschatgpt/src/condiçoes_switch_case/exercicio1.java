package condiçoes_switch_case;

import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero de 1 a 7: ");
        var options = input.nextInt();

        switch (options) {
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda");
            case 3 -> System.out.println("Terça");
            case 4 -> System.out.println("Quata");
            case 5 -> System.out.println("Quinta");
            case 6  -> System.out.println("Sexta");
            case 7 -> System.out.println("Sabado");
            default -> System.out.println("opçao invalida");
        }
    }
}
