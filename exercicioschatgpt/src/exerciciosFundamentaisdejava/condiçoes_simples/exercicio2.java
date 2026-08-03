package exerciciosFundamentaisdejava.condiçoes_simples;

import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        var numero = input.nextInt();

        if (numero > 0) {

            System.out.println("numero positivo: " + numero);
        }
        else if (numero < 0) {
            System.out.println("numero negativo: " + numero);
        }
        else {
            System.out.println("numero igual a zero: " + numero);
        }
    }
}
