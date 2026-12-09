package exercicios.exercicio1;

public record SMS() implements ServiçodeMensagem {
    @Override
    public void enviarmensagem(String mensagem) {

        System.out.println("isso é uma mensagem de SMS");
    }

}
