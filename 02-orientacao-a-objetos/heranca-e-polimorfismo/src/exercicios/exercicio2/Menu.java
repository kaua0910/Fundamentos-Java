package exercicios.exercicio2;

public class Menu {

    public static void main(String[] args) {
        Gerente gerente= new Gerente("12", "kaua@gmail", "kaua");
        Vendedor vendedor= new Vendedor("123", "karim@gmail", "karim");
        Atendente atendente = new Atendente("1234", "pitter", "pitter");


//        gerente.realizarLogin();
//        gerente.gerarRelatorioFinanceiro();
//        gerente.consultarVendas();
//        gerente.alterarSenha("1234");
//        System.out.println(gerente.getSenha());
//        gerente.realizarLogoff();
//
//        vendedor.realizarLogin();
//        System.out.println(vendedor.getSenha());
//        vendedor.realizarVendas();
//        vendedor.realizarVendas();
//        vendedor.realizarVendas();
//        vendedor.consultarVendas();
//        vendedor.alterarSenha("123456");

        atendente.realizarLogin();
        System.out.println("voce possui: " + atendente.getValorEmCaixa() + " no caixa");
        atendente.receberPagamentos(100);
        System.out.println("voce possui: " + atendente.getValorEmCaixa() + " no caixa");
        atendente.receberPagamentos(50);
        System.out.println("voce possui: " + atendente.getValorEmCaixa() + " no caixa");
        atendente.fecharCaixa();
        System.out.println("voce possui: " + atendente.getValorEmCaixa() + " no caixa");



    }
}
