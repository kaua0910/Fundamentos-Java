package exercicios.exercicio2;


import java.util.Scanner;

public class Main {

    private static final Scanner input = new Scanner(System.in);
    private final static funcoesDoCarro funcionalidades = new funcoesDoCarro();


    public static void main(String[] args) {
        System.out.println("carro esta desligado: ");
        var options = -1;
        do{
        System.out.println("1- Ligar o carro: ");
        System.out.println("2- Desligar o carro: ");
        System.out.println("3- Acelerar: ");
        System.out.println("4- Diminuir velocidade: ");
        System.out.println("5- Virar o carro: ");
        System.out.println("6- verificar velocidade: ");
        System.out.println("7- trocar de marcha: ");
        System.out.println("0- sair: ");
        options = input.nextInt();
        input.nextLine();

        switch(options){
            case 1-> funcionalidades.ligar();
            case 2-> funcionalidades.desligar();
            case 3-> funcionalidades.acelerar();
            case 4-> funcionalidades.diminuirVelocidade();
            case 5->virandoOCarro();
            case 6->funcionalidades.getVelocidade();
            case 7->trocandoDeMarcha();
            case 0->System.exit(0);
        }
        }while(options != 0);
    }
    private static void virandoOCarro(){
        System.out.println("vc quer ir para a esquerda ou para a direita: ");
        funcionalidades.setVirar(input.nextLine());

    }
    private static void trocandoDeMarcha(){
        System.out.println("deseja diminuir ou aumentar a sua marcha: ");
        funcionalidades.trocarDeMarcha(input.nextInt());
    }
}
