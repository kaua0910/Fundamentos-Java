package Aula1;

import java.time.OffsetDateTime;

public class Caracteries {

    private final String nome;

    private int idade;

    private int lastYear = OffsetDateTime.now().getYear();


    public Caracteries(String nome, int idade) {
        this.nome = nome;
        this.idade = 1;
        return;
    }



    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public void IncAge(){
        if (this.lastYear >= OffsetDateTime.now().getYear()) return;

        this.idade+=1;
        this.lastYear=OffsetDateTime.now().getYear();
    }




}
