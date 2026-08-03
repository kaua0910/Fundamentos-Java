package condiçoes_switch_case;

import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Digite o mes de 1 a 12: ");
        var options = input.nextInt();

        var mensagem = switch(options){
            case 12,1,2 ->"verao";


            case 3,4,5 ->  "outono";


            case 6,7,8 -> "inverno";


            case 9,10,11 -> "primavera";
            default -> "invalido";


        };
        System.out.println(mensagem);
    }
}
