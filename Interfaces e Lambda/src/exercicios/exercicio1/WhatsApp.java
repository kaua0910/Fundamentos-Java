package exercicios.exercicio1;

public record WhatsApp() implements ServiçodeMensagem {
    @Override
    public void enviarmensagem(String mensagem) {
        System.out.println("isso é uma mensagem de WhatsApp");
    }
}
