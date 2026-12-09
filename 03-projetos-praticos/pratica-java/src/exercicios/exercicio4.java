package exercicios;

import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o numero inicial");
        int numero1 = input.nextInt();


        while (true) {

            System.out.println("Digite o numero de verificao");
            int numero2 = input.nextInt();


            if (numero2 < numero1) {

                System.out.println("digite outro numero");
                continue;

            }
            var resultado = numero1/numero2;
                System.out.printf("%s %% %s = %s\n", numero1, numero2, resultado);

            if (resultado != 0){
                break;
            }
        }

    }
}
