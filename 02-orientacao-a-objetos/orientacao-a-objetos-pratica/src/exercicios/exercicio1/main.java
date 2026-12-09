package exercicios.exercicio1;

import java.util.Scanner;



public class main {
    private static final Scanner input = new Scanner(System.in);

    private static contaBancaria contaBancaria;

    public static void main(String[] args) {
        input.useDelimiter("\\n");


        System.out.println("Digite o valor de deposito inicial: ");
        double depositoInicial = input.nextDouble();

        contaBancaria =
                new contaBancaria(depositoInicial);


        var options = -1;
        do {
            System.out.println("\nEscolha uma das opçoes: \n");
            System.out.println("1- Consultar saldo: ");
            System.out.println("2- Consultar cheque especial: ");
            System.out.println("3- Depositar dinheiro: ");
            System.out.println("4- Sacar dinheiro: ");
            System.out.println("5- Pagar um boleto: ");
            System.out.println("6- verificar se a conta esta usando um cheque especial: ");
            System.out.println("0- Sair: ");
            options = input.nextInt();
            input.nextLine();


        switch (options) {
            case 1-> contaBancaria.getSaldo();


            case 2-> contaBancaria.getChequeEspecial();


            case 3-> depositoDeDinheiro();


            case 4-> sacarDinheiro();


            case 5->pagarBoleto();


            case 6-> VerifyChequeEspecial();


            case 0-> System.exit(0);

            default -> System.out.println("Opçao invalida");
            }
        }while (options !=0);

}



        private static void depositoDeDinheiro(){
                System.out.println("Digite o valor que deseja depositar: ");
            contaBancaria.setDinheiro(Double.parseDouble(input.nextLine()));
                System.out.println("agr sua conta possui: "+ contaBancaria.getSaldo() + "RS");

    }
    private static void sacarDinheiro(){
        System.out.println("Digite o valor que deseja sacar: ");
        contaBancaria.setSacarDinheiro(Double.parseDouble(input.nextLine()));

    }
    private static void pagarBoleto(){
        System.out.println("Digite o valor que deseja pagar: ");
        contaBancaria.setPagarBoleto(Double.parseDouble(input.nextLine()));
    }
    private static void VerifyChequeEspecial(){
        contaBancaria.verificarChequeEspecial();
    }


}
