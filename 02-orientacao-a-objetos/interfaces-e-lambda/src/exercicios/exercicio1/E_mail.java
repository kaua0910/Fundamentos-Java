package exercicios.exercicio1;

public record E_mail() implements ServiçodeMensagem {
    public void enviarmensagem(String mensagem) {
        System.out.println("isso é uma mensagem de EMAIL");
    }
}
