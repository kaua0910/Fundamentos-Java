package exerciciosFundamentaisdejava.Strings_e_comparação;

import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite a comando: ");
        var comando1 = input.nextLine();

        String comando = "INICIAR",  comando2 = "Pausar" , comando3 = "Finalizar";
        if (comando1.equals("INICIAR")) {

            System.out.println("Digite aprovado: ");
        }

        else if (comando1.equals("PAUSAR")) {
            System.out.println("Comando aprovado: ");

        }
        else if (comando1.equals("Finalizar")) {
            System.out.println("Comando aprovado: ");
        }
        else {
            System.out.println("Comando invalido: ");
        }

    }
}
