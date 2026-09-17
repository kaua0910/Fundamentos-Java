package exercicios.exercicio2;

public record Alimentaçao(double valor) implements AtributosdeProdutos {



    @Override
    public double CalcularImposto() {
        return valor * 0.01;
    }
}
