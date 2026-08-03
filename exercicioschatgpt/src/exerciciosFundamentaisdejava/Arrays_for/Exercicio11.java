package exerciciosFundamentaisdejava.Arrays_for;

import java.util.Arrays;

public class Exercicio11 {
    public static void main(String[] args) {

        int [] numeros = new int [5];

        numeros[0] = 10;
        numeros[1] = 2;
        numeros[2] = 300;
        numeros[3] = 450;
        numeros[4] = 500;

        int maiorNumero = numeros[0];

        for (int i = 0 ; i < numeros.length ; i++){
            if(numeros[i] > maiorNumero){

                maiorNumero = numeros[i];

            }
        }
        System.out.println("esse é o maior numero: " + maiorNumero);
    }
}
C:\Users\USER\IdeaProjects\exercicioschatgpt