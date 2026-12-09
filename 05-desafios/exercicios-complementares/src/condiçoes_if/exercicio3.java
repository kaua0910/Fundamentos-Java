package condiçoes_if;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();
        input.nextLine();
        System.out.println("vc esta acompanhado? (s/n)");
        var estaAcompanhado = input.nextLine().equalsIgnoreCase("s");

        var PodeEntrar = (idade >=18) || (idade == 16 && estaAcompanhado) || (idade == 17 && estaAcompanhado);
        var Menssagem = PodeEntrar
                ?
                nome + ", vc pode entrar":
                nome  + ", vc n pode entrar";

        System.out.println(Menssagem);
    }
}
