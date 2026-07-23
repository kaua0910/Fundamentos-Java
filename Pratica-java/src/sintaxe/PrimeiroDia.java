package sintaxe;

import java.util.Scanner;

public class PrimeiroDia {
    public static void main(String[] args) {
var scanner = new Scanner(System.in);
System.out.println("valor da compra: ");
double compra = scanner.nextDouble();
System.out.println("vc é cliente vip? ");
boolean clienteVip = scanner.nextBoolean();


double valorFinal;

if (compra >= 100 && clienteVip) {
            System.out.println("vc tem desconto de 20%!!");
            valorFinal = compra - (compra * 0.20);
            System.out.println(valorFinal);}
else if (clienteVip) {
   System.out.println("vc tem desconto de 10%!!");
    valorFinal = compra - (compra * 0.10);
    System.out.println(valorFinal);
}
else if (compra >= 100) {
    System.out.println("vc tem desconto de 10%!!");
    valorFinal= compra -( compra * 0.10);
    System.out.println(valorFinal);


}
else {
    valorFinal= compra;
    System.out.format("vc n tem desconto" + ", então o valor fica esse: " + valorFinal);
}

    }
}

//so pode entrar nesse filme se tiver mais de 18 anos, ou se tive 14 anos ou mais e tiver acompanhado


//siginificado de "&&" = "e", exemplo: pra vc dirrigir vc precisar ter 18 anos e\&& ter carteira
//signicado de "||" = "ou", exemplo: pra vc dirrigir vc precisa ter 18 anos ou\|| ter autorrizaçao dos pais
//e juntando os dois pode ficar assim: pra vc dirrigir vc precisa ter 18 anos ou\|| ter autorrizaçao dos pais e\&& 16anos
//e tb tem a opçao de vc colocar uma "!" antes da variavel ai vai inverter o sentido, se vc por "true" vai ser falso, e se vc colocar "false" vai ser true
//%b    // boolean: true ou false
//%.2f  // número decimal com 2 casas
//        %d    // número inteiro
//%s    // texto
//
//
//

//Java usa &&, ||, !
//Python usa and, or, not
//
//Java usa else if
//Python usa elif
//
//Java usa System.out.println()
//Python usa print()







//        var scanner = new Scanner(System.in);
//        System.out.println("Quantos anos vc tem? ");
//        var age = scanner.nextInt();
//        System.out.println("Voce é emancipado? ");
//        var isEmancepated = scanner.nextBoolean();
//        var canDrive = age >= 18 || (isEmancepated && age >= 16);
//        System.out.format("vc pode dirigir se tiver mais de 18 anos ou for emancipado , vc tem algum desses? (%b) \n" , !canDrive ,  isEmancepated);
//        System.out.println("quanto é 2 + 2");
//        var numero = scanner.nextInt();
//        var resultado = numero == 4;
//        System.out.format(" vc acertou? (%b)" , !resultado);


