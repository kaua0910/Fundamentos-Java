package exercicios;

import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite seua altura: ");
        float altura = input.nextFloat();
        System.out.println("Digite seu peso: ");
        float peso = input.nextFloat();

        float resultado = peso/(altura*altura);

        if (resultado <= 18.5){

            System.out.printf("vc esta com %s, e esta abaixo do peso",  resultado);
        }
        else if (resultado >= 18.6 && resultado <= 24.9){

            System.out.printf("vc esta com %s, e esta na media do peso",  resultado);
        }
        else {
            System.out.println("vc esta acima do peso");
        }
    }
}
