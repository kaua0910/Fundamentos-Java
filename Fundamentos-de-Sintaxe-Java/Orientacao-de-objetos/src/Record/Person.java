package Record;

public record Person(String nome, int idade) {

    public Person{


    }


    public Person(String nome){
        this(nome,01);
    }

    public String getInf(){
        return "Nome: " + nome + "age: " + idade;
    }
}

