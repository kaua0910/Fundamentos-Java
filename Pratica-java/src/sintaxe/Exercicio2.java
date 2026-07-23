package sintaxe;

import java.util.Scanner;
public class Exercicio2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o valor do base do quadrado: ");
        double base = input.nextDouble();

        System.out.println("Digite o valor do lado do quadrado: ");
        double altura = input.nextDouble();

        double area = base*altura;
        System.out.println("área do quadrado: " + area);

    }
}
