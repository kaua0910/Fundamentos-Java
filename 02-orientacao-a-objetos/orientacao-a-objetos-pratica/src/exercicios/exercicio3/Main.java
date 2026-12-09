package exercicios.exercicio3;

import java.util.Scanner;

public class Main {      private static final Scanner input = new Scanner(System.in);
    private final static PetMachine petMachine = new PetMachine();

    public static void main(String[] args) {


       var options = -1;

       do { System.out.println("\nEscolha uma das opçoes: \n");
           System.out.println("1- Dar banho no pet: ");
           System.out.println("2- Abastecer a maquina com agua: ");
           System.out.println("3- Abastecer a maquina com shampoo: ");
           System.out.println("4- Verificar a agua da maquina: ");
           System.out.println("5- Verificar o shampoo da maquina: ");
           System.out.println("6- Verificar se tem pet na maquina : ");
           System.out.println("7- Colocar pet na maquina: ");
           System.out.println("8- Retirar pet da maquina: ");
           System.out.println("9- Limpar a maquina: ");
           System.out.println("0- Sair: ");
           options = input.nextInt();
           input.nextLine();


           switch (options) {

               case 1-> petMachine.takeShowerInAPet();

                   case 2 -> setWater();

               case 3->
                   setShampoo();


               case 4 -> {
                   verifyWater();
               }

               case 5->
                   verifyShampoo();


               case 6-> checkIfHAsPetInMachine();

               case 7 -> setPetInPetMachine();


               case 8 -> petMachine.removePet();

               case 9 -> petMachine.washMachine();

               case 0-> {
                   System.out.println("Encerrando o programa...");
                   return;
               }


               default -> System.out.println("Opçao invalida");
           }
       } while (options !=0);

    }

    private static void setWater(){
        System.out.println("Tentando colocar agua na maquina");
        petMachine.addWater();
    }

    private static void setShampoo(){
        System.out.println("Tentando colocar shampoo na maquina");
        petMachine.addShampoo();
    }

    private static void verifyShampoo() {
        var amount = petMachine.getShampoo();
        System.out.println("a maquina esta no momento com " + amount + "litros de shampoo");
    }
    private static void verifyWater() {
        var amount = petMachine.getWater();
        System.out.println("a maquina esta no momento com " + amount + "litros de agua");
    }

    private static void checkIfHAsPetInMachine() {
        var hasPet = petMachine.hasPet();
        System.out.println(hasPet ? "tem pete na maquina" : " nao tem pete na maquina");
    }

    public static void setPetInPetMachine(){

        String name = "";
        while (name.isBlank()) {
            System.out.println("Digite o nome do pet: ");
            name = input.nextLine();

        }
       var pet = new Pet(name);
        petMachine.setPet(pet);


    }


}
