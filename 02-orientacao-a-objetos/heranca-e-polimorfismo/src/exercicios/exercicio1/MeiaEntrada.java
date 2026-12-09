package exercicios.exercicio1;

public class MeiaEntrada extends Ingresso{



    public MeiaEntrada(double valor, String nome, boolean dublado
                                ) {
        super(valor, nome, dublado);
    }

    @Override
    public double ValorReal() {
        return  this.valor * 0.5;
    }
}
