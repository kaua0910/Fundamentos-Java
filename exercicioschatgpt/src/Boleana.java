import java.util.Scanner;

public class Boleana {
    public static boolean PodeEntrar(boolean ingresso , int idade){
    return   ingresso && idade >= 18;
    }
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Vc possui engresso: sim|nao: ");
    String resposta = input.nextLine();


    System.out.println("Digite o segundo numero: ");
    int idade = input.nextInt();

    boolean ingresso = resposta.equalsIgnoreCase("sim");
    boolean MaiorDeIdade = idade >= 18;

    boolean resultado = PodeEntrar(ingresso, idade) ;

    if (resultado){
        System.out.println("acesso liberado");
    }
    else if (!MaiorDeIdade && !ingresso){
        System.out.println("acesso negado: vc nn possui idade");
    }
    else if (!ingresso) {
        System.out.println("acesso negado: vc nn possui ingresso");

    }
    else {
        System.out.println("acesso negado: vc nao possui idade");
    }
input.close();
    }
}
