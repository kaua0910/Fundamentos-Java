package sintaxe;

import java.util.Scanner;

public class Revisao {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("valor da compra");
        double valorCompra = input.nextDouble();
        System.out.println("vc é cliente vip?");
        boolean clienteVip = input.nextBoolean();
        double valorFinal;

        if (clienteVip && valorCompra >= 100) {
            valorFinal = valorCompra - (valorCompra * 0.20);

        } else if (clienteVip ) {
            valorFinal = valorCompra - (valorCompra * 0.10);

        } else if (valorCompra >= 100) {
            valorFinal = valorCompra - (valorCompra * 0.10);

        } else {
            valorFinal = valorCompra;

        }
        System.out.println("valor da compra: " + valorFinal);
    }
}