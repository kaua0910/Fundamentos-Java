package exercicios.exercicio2;

public record Cultura(double valor) implements AtributosdeProdutos{
    @Override
    public double CalcularImposto() {
        return valor * 0.04;
    }
}
