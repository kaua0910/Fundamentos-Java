package exercicios.exercicio2;

public record Vestuario(double valor) implements AtributosdeProdutos{
    @Override
    public double CalcularImposto() {
        return valor * 0.025;
    }
}
