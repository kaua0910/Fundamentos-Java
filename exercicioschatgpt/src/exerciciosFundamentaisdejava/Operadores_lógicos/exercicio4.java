package exerciciosFundamentaisdejava.Operadores_lógicos;

import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um nota: ");
        var nota = input.nextDouble();

        if ((nota >= 7) && (nota <= 10)) {
            System.out.println("aprovado: " + nota);

        }
        else if ((nota >= 5 && nota <=6.9)){
            System.out.println("recuperaçao: " + nota);
        }
        else if ((nota <= 5)) {
            System.out.println("reprovado: " + nota);
        }
        else {
            System.out.println("nota invalida: " + nota);
        }
    }
}
