package exercicios;

import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Digite um numero:");
        var numero = input.nextInt();

        for (int i = 1; i <= numero; i++) {
            System.out.println(i * numero);
        }







    }
}
