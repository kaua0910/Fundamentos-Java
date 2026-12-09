# 📦 Classes e Objetos em Java

> **Objetivo:** Entender a base da Programação Orientada a Objetos (POO), aprendendo o que são Classes, Objetos, Atributos, Métodos, Construtores, Getters, Setters, `private`, `public`, `final`, `this` e `return`.

---

# 🧠 Antes de olhar o código

Imagine uma fábrica de carros.

Existe um projeto chamado:

```text
Carro
```

A partir desse projeto são fabricados vários carros:

```text
🚗 Civic
🚗 Corolla
🚗 Uno
🚗 Gol
```

Todos possuem:

* Cor
* Modelo
* Ano
* Velocidade

Perceba uma coisa:

❌ O carro NÃO é a classe.

✅ A classe é o projeto usado para fabricar vários carros.

Cada carro fabricado é chamado de **Objeto**.

---

# 📦 O que é uma Classe?

Uma **Classe** é um molde (modelo) que define:

* Quais informações um objeto terá.
* Quais ações ele poderá realizar.

Exemplo:

```java
public class Pessoa {

}
```

A classe ainda não é uma pessoa.

Ela apenas descreve como uma pessoa deve ser.

---

# 👤 O que é um Objeto?

Objeto é uma instância (uma cópia) da classe.

Exemplo:

```java
var male = new Caracteries("Kaua", 10);

var female = new Caracteries("Maria", 12);
```

Visualmente:

```text
          Classe
      Caracteries
            │
     ┌──────┴──────┐
     │             │
   male         female
```

Cada objeto possui seus próprios dados.

```text
male

Nome = Kaua
Idade = 10
```

```text
female

Nome = Maria
Idade = 12
```

---

# 📝 Atributos

São as características do objeto.

Exemplo:

```java
private final String nome;

private int idade;

private int lastYear;
```

Essas variáveis pertencem a cada objeto criado.

Por exemplo:

```text
male.nome = Kaua

female.nome = Maria
```

Cada objeto guarda seus próprios valores.

> 💡 Pense nos atributos como as características de uma pessoa: nome, idade, altura, peso...

---

# 🔒 private

```java
private int idade;
```

## O que significa?

Significa que **somente a própria classe pode acessar essa variável**.

Outra classe NÃO consegue fazer:

```java
female.idade;
```

Isso gera erro.

---

## Por que usamos `private`?

Para proteger os dados do objeto.

Imagine se qualquer parte do programa pudesse fazer:

```java
female.idade = -100;
```

ou

```java
female.idade = 9999;
```

Não faria sentido.

Por isso escondemos os atributos e controlamos o acesso por meio dos métodos.

Esse conceito é chamado de **Encapsulamento**.

---

# 🌎 public

```java
public String getNome()
```

## O que significa?

Significa que qualquer classe pode acessar esse método.

Por isso conseguimos fazer:

```java
female.getNome();
```

---

# 📌 final

```java
private final String nome;
```

## O que significa?

A variável pode receber um valor apenas uma vez.

Exemplo:

```java
this.nome = nome;
```

Depois disso:

```java
this.nome = "Pedro";
```

❌ Não pode.

Vai gerar erro.

### Pense assim

O nome funciona como um documento de identidade.

Depois que o objeto é criado, ele não muda.

---

# ⚙️ Construtor

O construtor é executado automaticamente quando criamos um objeto.

Exemplo:

```java
public Caracteries(String nome, int idade){

}
```

Quando fazemos:

```java
new Caracteries("Maria", 12);
```

O Java chama esse construtor automaticamente.

---

## Fluxo

```text
new Caracteries("Maria",12)

↓

Construtor

↓

Objeto criado
```

---

# ⚠️ Erro encontrado no seu código

Você escreveu:

```java
this.idade = 1;
```

Então, mesmo criando:

```java
new Caracteries("Maria",12);
```

O objeto ficará:

```text
Maria

Idade = 1
```

O correto é:

```java
this.idade = idade;
```

Assim a idade passada no construtor será utilizada.

---

# 🎯 this

Essa é uma das palavras mais importantes da POO.

Imagine o construtor:

```java
public Caracteries(String nome, int idade)
```

Existem duas variáveis chamadas **nome**.

Uma é o parâmetro.

Outra é o atributo da classe.

Visualmente:

```text
Parâmetro

nome

↓

"Kaua"
```

```text
Objeto

nome

↓

?
```

Quando fazemos:

```java
this.nome = nome;
```

Estamos dizendo:

```text
A variável do objeto

↓

recebe

↓

o valor do parâmetro.
```

Visualmente:

```text
this.nome
     ↑
atributo

=

nome
↑
parâmetro
```

> 💡 Sempre que aparecer `this`, pense:
>
> **"Estou falando do objeto atual."**

---

# 📥 Getter

Getter significa:

> **Pegar uma informação.**

Exemplo:

```java
public String getNome(){

    return this.nome;

}
```

Quando fazemos:

```java
female.getNome();
```

O Java executa:

```text
Objeto

↓

getNome()

↓

return nome

↓

Maria
```

---

Outro exemplo:

```java
female.getIdade();
```

Retorna:

```text
12
```

---

# 📤 Setter

Setter significa:

> **Alterar uma informação.**

Exemplo:

```java
public void setIdade(int idade){

    this.idade = idade;

}
```

Agora podemos fazer:

```java
female.setIdade(25);
```

Resultado:

```text
Idade = 25
```

---

## Por que usar Setter?

Porque podemos validar os dados antes de alterar.

Exemplo:

```java
public void setIdade(int idade){

    if(idade >= 0){

        this.idade = idade;

    }

}
```

Agora nunca será possível colocar idade negativa.

---

# 🔄 Método

Métodos representam ações.

Exemplo:

```java
public void IncAge(){

}
```

Esse método aumenta a idade.

```java
idade++;
```

Visualmente:

```text
10

↓

11
```

---

# 🔙 return

`return` significa:

> **Devolver um valor para quem chamou o método.**

Exemplo:

```java
return this.nome;
```

Quem chamou:

```java
female.getNome();
```

recebe:

```text
Maria
```

---

# 🧠 Fluxo completo do programa

```text
main()

↓

new Caracteries("Maria",12)

↓

Construtor

↓

this.nome = nome

↓

this.idade = idade

↓

Objeto criado

↓

female.getNome()

↓

return nome

↓

Maria
```

---

# 📌 Resumo

| Conceito   | Explicação                                  |
| ---------- | ------------------------------------------- |
| Classe     | Molde usado para criar objetos.             |
| Objeto     | Instância criada a partir da classe.        |
| Atributo   | Característica do objeto.                   |
| Método     | Ação que o objeto pode realizar.            |
| Construtor | Inicializa o objeto quando usamos `new`.    |
| `private`  | Apenas a própria classe pode acessar.       |
| `public`   | Qualquer classe pode acessar.               |
| `final`    | O valor só pode ser definido uma vez.       |
| Getter     | Lê um atributo.                             |
| Setter     | Altera um atributo de forma controlada.     |
| `this`     | Refere-se ao objeto atual.                  |
| `return`   | Devolve um valor para quem chamou o método. |

---

# 💡 Dicas para lembrar

📌 **Classe** → É o projeto.

📌 **Objeto** → É o produto criado a partir do projeto.

📌 **Atributo** → Características do objeto.

📌 **Método** → O que o objeto sabe fazer.

📌 **Getter** → Pega uma informação.

📌 **Setter** → Altera uma informação.

📌 **private** → Protege os dados.

📌 **public** → Permite acesso externo.

📌 **this** → Refere-se ao próprio objeto.

📌 **return** → Devolve um resultado.

---

# 🚀 O que estudar depois

Depois de dominar Classes e Objetos, a sequência natural é:

1. Encapsulamento (mais a fundo)
2. Construtores sobrecarregados
3. Métodos estáticos (`static`)
4. Herança
5. Polimorfismo
6. Classes abstratas
7. Interfaces
8. Collections (`ArrayList`, `HashMap`, etc.)

> ⭐ Dominar Classes e Objetos é a base da Programação Orientada a Objetos. Quase tudo em Java gira em torno desse conceito.
