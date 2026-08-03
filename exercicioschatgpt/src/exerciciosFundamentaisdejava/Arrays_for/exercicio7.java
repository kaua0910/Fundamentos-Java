package exerciciosFundamentaisdejava.Arrays_for;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] numeros = input.nextLine().split("\\s+");

        String numerobuscado = input.nextLine();

        int contador = 0;

        for (int i =0; i<numeros.length; i++) {
            if (numerobuscado.equals(numeros[i])){
                contador++;
            }


        }
        System.out.println(contador);



    }
}
