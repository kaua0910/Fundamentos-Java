package exercicios.exercicio1;

public record Redes_Sociais() implements ServiçodeMensagem {
    @Override
    public void enviarmensagem(String mensagem) {
        System.out.println("isso é uma mensagem de Redes Sociais");
    }
}
