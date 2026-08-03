import java.util.Scanner;

public class ParouImpar {
    public static void MostrarMenu(){
        System.out.println("1- somar");
        System.out.println("2- subtrair");
        System.out.println("3- multiplicar");
        System.out.println("4- dividir");


    }
    public static void mostraroResultado(int resultado){
        System.out.println("Resultado: " +resultado);
    }
    public static void main(String[] args) {
MostrarMenu();
Scanner input = new Scanner(System.in);
System.out.println("escolha aopçao ");
String opcao = input.nextLine() ;
System.out.println("digiti um numero:");
int a = input.nextInt();
System.out.println("digiti um numero:");
int b = input.nextInt();
int resultado = 0;

if (opcao.equals("somar")){

    resultado = a+b;

}
else if (opcao.equals("subtrair")){
    resultado = a-b;

}
else if (opcao.equals("multiplicar")){
    resultado = a*b;

}
else if (opcao.equals("dividir")){
    if (b == 0){
System.out.println("nao é possivel dividir");
    }
else{resultado = a/b;
        }



    }
else {
    System.out.println("nao teve nenhuma opçao selecionada ");
}
mostraroResultado(resultado);
    }

}

