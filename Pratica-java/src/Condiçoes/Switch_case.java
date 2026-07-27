package Condiçoes;

import java.util.Scanner;

public class Switch_case {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Digite um numero de 1 a 7 : ");
        var options = input.nextInt();

        var menssagem = switch (options){

            case 1, 7 ->{
                var day = options == 1 ? "domingo" : "sabado";
                yield String.format("hoje é %s, fim de semana", day);
            }
            case 2 -> "Segunda";
            case 3 -> "Terça";
            case 4 -> "Quarta ";
            case 5 -> "Quinta ";
            case 6 -> "Sexta";
            default -> "invalido";


        };
        System.out.println(menssagem);
//        switch (options){
//            case 1:
//                System.out.print("Domingo");
//                break;
//
//            case 2:
//                System.out.print("Segunda");
//                break;
//
//            case 3:
//                System.out.print("Terça");
//                break;
//
//            case 4:
//                System.out.print("Quarta ");
//                break;
//
//            case 5:
//                System.out.print("Quinta");
//                break;
//
//            case 6:
//                System.out.print("Sexta");
//                break;
//                case 7:
//                    System.out.println("Sabado");
//                    break;
//
//                    default:
//                        System.out.println("opçao invalida");
//
//        }
//        switch (options){
//            case 1 -> System.out.println("Domingo");
//            case 2 -> System.out.println("Segunda");
//            case 3 -> System.out.println("Terça");
//            case 4 -> System.out.println("Quarta ");
//            case 5 -> System.out.println("Quinta ");
//            case 6 -> System.out.println("Sexta");
//            case 7 -> System.out.println("Sabado");
//            default -> System.out.println("invalido");
//        }





    }
}
