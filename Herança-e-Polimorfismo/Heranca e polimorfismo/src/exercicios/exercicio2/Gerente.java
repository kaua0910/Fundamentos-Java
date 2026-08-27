package exercicios.exercicio2;

public class Gerente extends Usuario {

    public Gerente(String senha, String email, String nome) {
        super(senha,
                email,
                nome,
                true
                );
    }







    public void gerarRelatorioFinanceiro() {
        System.out.println("relatório gerado");
    }

    public void consultarVendas() {
        System.out.println("Consultando Vendas");
    }
}
