# 📦 Records em Java

> **Objetivo:** Entender o que é um `record`, quando utilizá-lo, suas vantagens e diferenças em relação a uma classe tradicional.

---

# 🧠 O que é um Record?

Um **Record** é um tipo especial de classe criado para representar objetos que **apenas armazenam informações**.

Em vez de escrever uma classe inteira com:

* atributos
* construtor
* getters
* `equals()`
* `hashCode()`
* `toString()`

o Java gera tudo isso automaticamente.

---

# 🤔 Por que o Record foi criado?

Imagine que queremos criar uma pessoa.

Usando uma classe comum:

```java
public class Person{

    private final String nome;
    private final int idade;

    public Person(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome(){
        return nome;
    }

    public int getIdade(){
        return idade;
    }

}
```

Mais de **15 linhas** apenas para guardar dois dados.

Com Record:

```java
public record Person(String nome, int idade){}
```

Pronto.

O Java cria tudo automaticamente.

---

# 📌 O que o Java gera automaticamente?

Quando escrevemos:

```java
public record Person(String nome, int idade){}
```

O Java cria automaticamente:

### Atributos

```java
private final String nome;

private final int idade;
```

---

### Construtor

```java
new Person("Pedro",20);
```

---

### Métodos de acesso

```java
person.nome();

person.idade();
```

Observe que **não existe `getNome()`**.

Nos Records usamos:

```java
nome()

idade()
```

---

### toString()

Podemos fazer:

```java
System.out.println(person);
```

Resultado:

```text
Person[nome=Pedro, idade=20]
```

---

### equals()

Compara dois objetos.

```java
Person p1 = new Person("Pedro",20);

Person p2 = new Person("Pedro",20);

System.out.println(p1.equals(p2));
```

Resultado:

```text
true
```

---

### hashCode()

Também é gerado automaticamente.

Muito utilizado em Collections como:

* HashMap
* HashSet

---

# 🔎 Entendendo seu código

Você criou:

```java
public record Person(String nome, int idade) {

}
```

Visualmente:

```text
Person

↓

nome

idade
```

Toda vez que criamos um objeto:

```java
var person = new Person("Pedro",18);
```

o objeto fica assim:

```text
Person

Nome = Pedro

Idade = 18
```

---

# 📌 Construtor Compacto

Você escreveu:

```java
public Person{

}
```

Esse é chamado de **Construtor Compacto**.

Ele é executado sempre que um objeto é criado.

Visualmente:

```text
new Person(...)

↓

Construtor Compacto

↓

Objeto criado
```

---

## Para que ele serve?

Principalmente para validar dados.

Exemplo:

```java
public Person{

    if(idade < 0){

        throw new IllegalArgumentException();

    }

}
```

Agora ninguém consegue criar:

```java
new Person("Pedro",-10);
```

---

# 📌 Construtor Secundário

Você escreveu:

```java
public Person(String nome){

    this(nome,1);

}
```

Esse construtor recebe apenas o nome.

Quando fazemos:

```java
new Person("Pedro");
```

o Java transforma isso em:

```java
new Person("Pedro",1);
```

Visualmente:

```text
new Person("Pedro")

↓

this(nome,1)

↓

new Person("Pedro",1)
```

---

# 📌 this(...)

Observe:

```java
this(nome,1);
```

Esse `this` é diferente do que vimos nas classes.

Na classe tradicional:

```java
this.nome = nome;
```

significa:

> atributo recebe o parâmetro.

No Record:

```java
this(nome,1);
```

significa:

> Chame outro construtor.

Isso é chamado de **sobrecarga de construtores**.

---

# 📌 Métodos personalizados

Você criou:

```java
public String getInf(){

    return "Nome: " + nome + " age: " + idade;

}
```

Mesmo sendo um Record, podemos criar métodos normalmente.

Depois:

```java
System.out.println(person.getInf());
```

Resultado:

```text
Nome: Pedro age: 1
```

---

# 📌 Acessando os dados

Na sua classe principal:

```java
var person = new Person("Pedro");
```

Depois:

```java
person.nome();
```

Resultado:

```text
Pedro
```

Observe:

Não usamos:

```java
getNome();
```

Nos Records usamos diretamente:

```java
nome();
```

Porque o Java gera esses métodos automaticamente.

---

# 📌 Record é Imutável

Esse é um dos conceitos mais importantes.

Quando fazemos:

```java
Person person = new Person("Pedro",18);
```

Depois NÃO podemos fazer:

```java
person.nome = "Maria";
```

Nem:

```java
person.idade = 20;
```

Nem criar setters.

Por quê?

Porque todos os atributos de um Record são automaticamente:

```java
private final
```

Ou seja:

* privados
* imutáveis

Depois que o objeto é criado, seus dados não mudam.

---

# 🤔 Classe ou Record?

Use **Classe** quando:

* O objeto muda de estado.
* Possui muitos comportamentos.
* Precisa de setters.
* Os atributos podem ser alterados.

Exemplo:

* Conta Bancária
* Funcionário
* Carrinho de Compras
* Cliente

---

Use **Record** quando:

O objeto apenas representa informações.

Exemplo:

* Pessoa
* Produto
* Endereço
* CEP
* CPF
* Coordenadas
* Resultado de uma consulta

---

# 📊 Comparação

| Classe               | Record                  |
| -------------------- | ----------------------- |
| Mais código          | Menos código            |
| Criamos getters      | Gerados automaticamente |
| Criamos construtor   | Gerado automaticamente  |
| Criamos `equals()`   | Gerado automaticamente  |
| Criamos `toString()` | Gerado automaticamente  |
| Pode ter setters     | Não possui setters      |
| Objetos podem mudar  | Objetos são imutáveis   |

---

# 🧠 Fluxo do seu programa

```text
main()

↓

new Person("Pedro")

↓

Construtor secundário

↓

this("Pedro",1)

↓

Construtor principal

↓

Objeto criado

↓

person.getInf()

↓

Nome: Pedro age: 1

↓

person.nome()

↓

Pedro
```

---

# 💡 Resumo

📌 **Record** → Uma versão simplificada de uma classe.

📌 **Objetivo** → Guardar informações com menos código.

📌 **Getters** → São gerados automaticamente (`nome()`, `idade()`).

📌 **Setters** → Não existem.

📌 **Atributos** → São automaticamente `private final`.

📌 **Imutabilidade** → Depois de criado, o objeto não pode ser alterado.

📌 **Construtor Compacto** → Serve para validar ou ajustar dados durante a criação do objeto.

📌 **Construtor Secundário** → Permite criar diferentes formas de instanciar o mesmo Record.

---

# 🚀 Quando usar Records?

Use um `record` quando seu objeto **representa um conjunto de dados que não deve mudar após ser criado**.

> ⭐ **Resumo em uma frase:** Um `record` é uma classe especial, mais curta e imutável, criada para representar dados de forma simples, segura e com muito menos código do que uma classe tradicional.
