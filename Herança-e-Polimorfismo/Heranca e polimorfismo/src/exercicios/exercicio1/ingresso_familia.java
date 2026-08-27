package exercicios.exercicio1;

public class ingresso_familia extends Ingresso{

    protected int numeroDePessoas;


    public ingresso_familia(double valor,
                            String nome,
                            boolean dublado

    ) {
        super(valor, nome, dublado);
    }

    @Override
    public double ValorReal() {
        var valorTotal = valor * numeroDePessoas;
        if (numeroDePessoas > 3) {
            var desconto = valorTotal * 0.05;
            return valorTotal - desconto;
        }

        return valorTotal;

    }
}
