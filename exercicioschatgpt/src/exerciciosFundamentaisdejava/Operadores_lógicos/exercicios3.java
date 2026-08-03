package exerciciosFundamentaisdejava.Operadores_lógicos;

import java.util.Scanner;

public class exercicios3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o usuario: ");
        var usuario = input.nextLine();

        System.out.println("Digite o senha: ");
        var senha = input.nextLine();

        String usuario1 = "admin";
        String senha1 = "1234";

        if (usuario.equals(usuario1) && senha.equals(senha1)) {
            System.out.println("acesso permitido: ");
        }
        else {
            System.out.println("acesso negativo: ");
        }
    }
}
