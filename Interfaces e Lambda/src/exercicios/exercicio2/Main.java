package exercicios.exercicio2;

import exercicios.exercicio3.Circle;
import exercicios.exercicio3.Geometricform;
import exercicios.exercicio3.Rectangle;

import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        int opcao;
        AtributosdeProdutos atributosdeProdutos = null;
        while (true) {

            System.out.print("escolha o alimento para calcular o imposto ");
            System.out.print("\n1- Alimentaçao \n");
            System.out.print("2- Saude e bem estar \n");
            System.out.print("3- Vestuario \n");
            System.out.print("4- Cultura \n");
            System.out.print("5- Sair ");

            opcao = input.nextInt();
            if (opcao == 1) {
                 atributosdeProdutos = alimentaçao();
            }
            else if (opcao == 2) {
                atributosdeProdutos = Saude_e_bem_estar();
            }
            else if (opcao == 3) {
                atributosdeProdutos = Vestuario();
            }else if (opcao == 4) {
                atributosdeProdutos = Cultura();
            }

            else if (opcao == 5) {
                break;
            }
            else {
                System.out.println("oçao invalida");
                continue;
            }

            System.out.println("O resultado do imposto é: " + atributosdeProdutos.CalcularImposto());



        }
    }


    private static AtributosdeProdutos alimentaçao() {
        System.out.print("Informe o alimento: ");
        var alimento = input.nextDouble();
        return new Alimentaçao(alimento);
    }

    private static AtributosdeProdutos Saude_e_bem_estar() {
        System.out.print("Informe o saude_e_bem_estar: ");
        var saude_e_bem_estar = input.nextDouble();
        return new Saude_e_BemEstar(saude_e_bem_estar);

    }
    private static AtributosdeProdutos Vestuario() {
        System.out.print("Informe o vestuario: ");
        var vestuario = input.nextDouble();
        return new Vestuario(vestuario);
    }
    private static AtributosdeProdutos Cultura() {
        System.out.print("Informe o cultura: ");
        var cultura = input.nextDouble();
        return new Cultura(cultura);
    }
}

