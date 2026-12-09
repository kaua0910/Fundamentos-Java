//import java.util.Scanner;
//
//public class SegundaFeira {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("qual o seu nome?");
//        String nome = input.nextLine();
//        System.out.println("qual a sua idade?");
//        int idade = input.nextInt();
//        System.out.println("Ola " + nome );
//
//
//
//
//
//
//        input.close();
//    }
//}

//import java.util.Scanner;
//
//public class SegundaFeira {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Digite um numero: ");
//        int A = input.nextInt();
//        System.out.print("Digite outro numero: ");
//        int B = input.nextInt();
//        if (A > B) {
//            System.out.println("o numero A é maior que o numero B, pois o numero é: " + A);
//        }
//    else if (A < B) {
//            System.out.println("o numero B é maior que o numero A, pois o numero é: " + B);
//        }
//    else if (A == B) {
//        System.out.println("os numeros sao iguais");
//        }
//    else {
//        System.out.println("erro");
//        }
//   input.close();
//    }
//
//}

//import java.util.Scanner;
//
//public class SegundaFeira {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Digite um numero: ");
//        double nota1 = input.nextDouble();
//        System.out.print("Digite outro numero: ");
//        double nota2 = input.nextDouble();
//    double resultado = (nota1 + nota2)/2;
//
//    if (resultado >= 7){
//        System.out.println("sua nota foi: " + resultado + " vc foi aprovado");
//    }
//    else if (resultado >= 6){
//        System.out.println("sua nota foi: " + resultado + " vc foi recuperaçao");
//    }
//    else{
//        System.out.println("sua nota foi: " + resultado + " vc foi reprovado");
//    }
// input.close();
//
//
//    }
//}

//import java.util.Scanner;
//
//public class SegundaFeira {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Digite um numero: ");
//        int numero = input.nextInt();
//        if (numero % 2 == 0) {
//            System.out.print("o numero: " + numero + " é par");
//
//        }
//    else if (numero % 2 == 1) {
//        System.out.println("o numero: " + numero + " é impar");
//        }
//    else {
//            System.out.println("erro, digite novamente");
//        }
//    input.close();
//    nesse exercicio poderia ser so o else no lugar do else if na parte do impar
//    }
//}

//import java.util.Scanner;
//
//public class SegundaFeira {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Digite a senha: ");
//        int senha = input.nextInt();
//    if (senha == 1234) {
//        System.out.print("acesso permitido: ");
//    }
//    else {
//        System.out.print("acesso negativo: ");
//    }
//    input.close();
//
//    }
//}

import java.util.Scanner;

public class SegundaFeira {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
   System.out.println("qual operaçao vc deseja: ");
    String operaçao = input.nextLine();
    System.out.println("digite numero1: ");
    int num1 = input.nextInt();
    System.out.println("digite numero2: ");
    int num2 = input.nextInt();
    int resultado = 0;

    if (operaçao.equals("soma")) {
        resultado = num1 + num2;
        System.out.println("Resultado: " + resultado);
    }
    else if (operaçao.equals("sub")) {
        resultado = num1 - num2;
        System.out.println("Resultado: " + resultado);
    }
    else if (operaçao.equals("div")) {
        if (num2 == 0) {
            System.out.println("numero n divisivel: ");
        }
        else
        resultado = num1 / num2;
        System.out.println("Resultado: " + resultado);


    }
    else if (operaçao.equals("mult")) {
    resultado = num1 * num2;
    System.out.println("Resultado: " + resultado);
    }
    else {
        System.out.println("nenhuma opçao selecionada");
    }
    }
}