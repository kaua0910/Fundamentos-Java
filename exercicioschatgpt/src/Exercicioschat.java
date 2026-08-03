import java.net.SocketOption;
import java.util.Scanner;

public class Exercicioschat {
public static int sum(int a, int b) {
return a+b;

}
public static int rest(int a, int b) {
    return a-b;
}
public static int multi(int a, int b) {
    return a*b;
}
public static int div (int a, int b){
    return a/b;

}
public static void main(String[] args) {

    Scanner number = new Scanner(System.in);

    System.out.println("me fale uma operaçao");
    String opcao = number.next();
    System.out.println("Digite um numero: ");
    int numero = number.nextInt();

    System.out.println("Digite outro numero: ");


    int numero2 = number.nextInt();

    int resultado = 0;

    if(opcao.equals("subtrair")){
        resultado = rest(numero,numero2);
        System.out.println("resultado é:" + resultado);
    }
    else if (opcao.equals("soma")){
resultado = sum(numero,numero2);
System.out.println("resultado é:" + resultado);
    }

    else if (opcao.equals("multi")){
        resultado = multi(numero,numero2);
        System.out.println("resultado é:" + resultado);
    }

    else if (opcao.equals("div")){
        if (numero2 == 0){
            System.out.println("nao é possivel dividir");
        }
        else {
        resultado = div(numero,numero2);
        System.out.println("resultado é:" + resultado);
        }
    }
    else  {
    System.out.println("nenhuma opcçao");
    }
number.close();
}
}


