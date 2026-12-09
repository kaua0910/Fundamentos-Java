package exercicios.exercicio2;

public class Atendente extends Usuario {

    private double valorEmCaixa;

    public double getValorEmCaixa() {
        return valorEmCaixa;
    }

    public Atendente(String senha, String email, String nome) {
        super(senha,
                email,
                nome,
                false
                );
    }



    public void receberPagamentos(double valor)
    {
        this.valorEmCaixa += valor;

    }
    public void fecharCaixa(){

        System.out.println("Fechando Caixa");
        valorEmCaixa = 0;
    }
}
