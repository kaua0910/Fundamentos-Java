package exercicios.exercicio1;

public class contaBancaria {
    private double saldo;

    private double chequeEspecial;

    private double valorUsadoChequeEspecial;


    public contaBancaria(double depositoInicial){
        if (depositoInicial <= 500) {
            this.chequeEspecial =50 ;

        }
        else {
            this.chequeEspecial = depositoInicial * 0.5;

        }

        saldo = depositoInicial;

    }

    public contaBancaria() {

    }


    public double getSaldo() {
        System.out.print("vc possui saldo: " + this.saldo);
        return this.saldo;
    }

    public void getChequeEspecial() {
        System.out.println("ChequeEspecial atual: " + this.chequeEspecial);
    }



    public void setDinheiro(double dinheiro) {

        if(this.saldo < 0){
            double valorusado = Math.abs(this.saldo);

            double taxa = valorusado * 0.2;

            this.saldo += dinheiro;

            if(this.saldo >= 0){
                this.saldo -= taxa;
                this.valorUsadoChequeEspecial = 0;
            } else{
                this.valorUsadoChequeEspecial = Math.abs(this.saldo);
            }
        }


     else {
        this.saldo += dinheiro;
    }

        System.out.println("Depósito realizado!");
        System.out.println("Saldo atual: R$ " + this.saldo);
}





    public void setSacarDinheiro(double sacarDinheiro) {



        if (sacarDinheiro > (this.saldo + this.chequeEspecial)) {
            System.out.println("saldo insuficiente, vc possui: " + this.saldo + "RS");
            return;
        }

        this.saldo -= sacarDinheiro;

        if (this.saldo < 0){
            this.valorUsadoChequeEspecial = Math.abs(this.saldo);
        }


        System.out .println("sacado com sucesso!" + " agr voce possui: "+ this.saldo+"RS");

    }
    public void setPagarBoleto(double boleto) {

        double limiteDisponivel = this.saldo + this.chequeEspecial;

        if (boleto > limiteDisponivel) {

            System.out.println("saldo insuficiente, vc possui: " + this.saldo + "RS");
            return;
        }
        this.saldo -= boleto;

        if (this.saldo < 0){
            this.valorUsadoChequeEspecial = Math.abs(this.saldo);
        }

        System.out.println("Boleto pago!");
        System.out.println("Agora você possui saldo de: " + this.saldo + " RS");
    }

    public void verificarChequeEspecial() {

        if (this.saldo < 0) {
//

            System.out.println("Você está usando o cheque especial.");
            System.out.println("Valor utilizado: R$ " + Math.abs(this.saldo));

        } else {
            System.out.println("Você não está usando o cheque especial.");
        }
    }





}
