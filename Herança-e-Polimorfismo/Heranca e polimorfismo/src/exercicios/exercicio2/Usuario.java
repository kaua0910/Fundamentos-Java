package exercicios.exercicio2;



public abstract class Usuario {


    protected String nome;

    protected String senha;

    protected String email;

    protected boolean administrador;


    public Usuario(String senha, String email,  String nome, boolean administrador) {
        this.nome = nome;
        this.senha = senha;
        this.email = email;
        this.administrador = administrador;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
this.senha = senha;

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
this.email = email;
    }

    public boolean getAdministrador() {
        return administrador;
    }


    public void realizarLogin(){

        System.out.println("Login realizado com sucesso!");
    }

    public void realizarLogoff(){
        System.out.println("Logoff realizado com sucesso!");

    }
    public void alterarSenha(String novasenha){
        setSenha(novasenha);
        System.out.println("Senha alterada realizada com sucesso! Sua nova senha é: " + novasenha );

    }
    public void alterarDados(String nome, String email){
        setNome(nome);
        setEmail(email);

    }
}
