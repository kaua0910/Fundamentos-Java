package exercicios.exercicio2;

public record Saude_e_BemEstar(double valor) implements AtributosdeProdutos{
    @Override
    public double CalcularImposto() {
        return valor * 0.015;
    }
}
