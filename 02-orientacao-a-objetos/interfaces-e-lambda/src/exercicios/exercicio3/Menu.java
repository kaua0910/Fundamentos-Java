package exercicios.exercicio3;

import java.util.Scanner;

public class Menu {


    private final static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {


        int opcao;
        Geometricform geometricform = null;
        while (true) {

            System.out.print("escolha a forma geometica para calcular a area: ");
            System.out.print("\n1- Quadrado \n");
            System.out.print("2- Retangulo \n");
            System.out.print("3- Circulo \n");
            System.out.print("4- Sair ");
            opcao = input.nextInt();
            if (opcao == 1) {
                geometricform = CreateSquare();
            }
            else if (opcao == 2) {
                geometricform=CreateRectangle();
            }
            else if (opcao == 3) {
                geometricform = Createcircle();
            }else if (opcao == 4) {
                break;
            }
            else {
                System.out.println("oçao invalida");
                continue;
            }

            System.out.println("O resultado da area é: " + geometricform.getArea());



        }
    }


    private static Geometricform CreateSquare() {
        System.out.print("Informe os tamanhos do lados: ");
        var slide = input.nextDouble();
        return new Square(slide);
    }

    private static Geometricform CreateRectangle() {
        System.out.print("Informe os tamanhos do altura: ");
        var altura = input.nextDouble();
        System.out.print("Informe os tamanhos do base: ");
        var base = input.nextDouble();
        return new Rectangle(altura, base);

    }
    private static Geometricform Createcircle() {
        System.out.print("Informe o raio: ");
        var raio = input.nextDouble();
        return new Circle(raio);
    }
}


