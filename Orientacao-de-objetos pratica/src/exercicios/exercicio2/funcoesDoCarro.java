package exercicios.exercicio2;

import java.util.Scanner;

public class funcoesDoCarro {
    private static final Scanner input = new Scanner(System.in);

    private boolean ligado;

    private int marchas;

    private int velocidade;






    public funcoesDoCarro() {

        this.ligado = false;
        this.velocidade = 0;
    }



    public void getVelocidade() {
        System.out.println("o carro esta na velocidade: " + this.velocidade);
    }


    public void setVirar(String direcao) {
        if (ligado) {
            if (this.velocidade >= 1 && this.velocidade <= 40){
                if(direcao.equalsIgnoreCase("direita")){
                    System.out.println("virando para a direita");

                } else if (direcao.equalsIgnoreCase("esquerda")) {
                    System.out.println("virando para a esquerda");
                }

            }


        }
    }



public void trocarDeMarcha(int marchas) {

        if ((marchas >= 0 && marchas <= 6) && (marchas == this.marchas +1 ) && ligado) {
            switch (marchas) {



                case 1-> {if (velocidade >= 0 && velocidade <= 20){

                    this.marchas = marchas;

                }
                }
                case 2-> {if (velocidade >= 20 && velocidade <= 40){
                    this.marchas = marchas;
                }}
                case 3-> {if (velocidade >= 40 && velocidade <= 60){
                    this.marchas = marchas;
                }}
                case 4-> {if (velocidade >= 60 && velocidade <= 80){
                    this.marchas = marchas;
                }}
                case 5-> {if (velocidade >= 80 && velocidade <= 100){
                    this.marchas = marchas;
                }}
                case 6-> {if (velocidade >= 100 && velocidade <= 120){
                    this.marchas = marchas;
                }}
            }


        } else if (marchas < this.marchas && marchas >= 0 && marchas <= 6 && marchas == this.marchas - 1 && ligado) {

            this.marchas = marchas;

            
        } else {
            System.out.println("marcha errada");
        }
}
public void acelerar(){
        if (ligado) {
            if (this.marchas != 0 && this.velocidade <120){
                switch (this.marchas) {
                    case 1-> {if (velocidade <20){
                        this.velocidade = velocidade + 1;
                    }}
                    case 2-> {if (velocidade < 40){
                        this.velocidade = velocidade + 1;
                    }}
                    case 3-> {if (velocidade < 60){
                        this.velocidade = velocidade + 1;
                    }}
                    case 4-> {if (velocidade < 80){
                        this.velocidade = velocidade + 1;
                    }}
                    case 5-> {if (velocidade < 100){
                        this.velocidade = velocidade + 1;
                    }}
                    case 6-> {if (velocidade < 120){
                        this.velocidade = velocidade + 1;
                    }}
                }


            }
        }
        else {
            System.out.println("o caro esta desligado");
        }
}
public void diminuirVelocidade(){
        if (ligado) {
            if (this.velocidade > 0 ){
                this.velocidade = velocidade - 1;
        }

    }
}

public void ligar(){
        if  (this.marchas ==0 && this.velocidade ==0) {
            System.out.println("o carro esta ligado!! ");
            this.ligado = true;

        }
}
public void desligar(){
    if  (this.marchas ==0 && this.velocidade ==0) {
        System.out.println("o carro esta desligado!! ");
        this.ligado = false;

    }
}

}
