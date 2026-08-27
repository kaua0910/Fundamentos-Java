package exercicios.exercicio2;

public class Vendedor extends Usuario {

    private int quantidadeDeVendas = 0;

    public Vendedor(String senha, String email, String nome) {
        super(senha,
                email,
                nome,
                false
                );
    }







    public void realizarVenda() {

        quantidadeDeVendas++;
    }
    public void consultarVendas() {

        System.out.println("Vendas realizadas" + this.quantidadeDeVendas);
    }
    public int getQuantidadeDeVendas() {
        return this.quantidadeDeVendas;
    }


}
