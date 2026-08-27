# 🔒 Encapsulamento em Java

> **Objetivo:** Entender o que é encapsulamento, por que ele existe e como usar `private`, `public`, getters e setters para proteger os dados de um objeto.

---

# 🧠 O que é Encapsulamento?

Encapsulamento é o princípio de **proteger os dados de um objeto**, permitindo que eles sejam acessados ou modificados apenas de maneira controlada.

Em outras palavras:

> **Os atributos ficam escondidos (`private`) e só podem ser acessados através de métodos (`getters` e `setters`).**

---

# 📦 Analogia: Um celular

Imagine um celular.

Você consegue:

* 📞 Fazer ligações
* 📷 Tirar fotos
* 🎵 Ouvir música

Mas você **não consegue mexer diretamente** nos componentes internos, como:

* Processador
* Memória RAM
* Placa-mãe

Por quê?

Porque o fabricante protege essas partes para evitar que o usuário estrague o aparelho.

Na programação fazemos exatamente a mesma coisa.

---

# ❌ Sem encapsulamento

Imagine esta classe:

```java
public class Pessoa {

    public String nome;
    public int idade;

}
```

Agora qualquer lugar do programa pode fazer:

```java
Pessoa pessoa = new Pessoa();

pessoa.nome = "Kaua";
pessoa.idade = -20;
```

Resultado:

```text
Nome = Kaua
Idade = -20
```

Isso não faz sentido.

O objeto ficou com um dado inválido.

---

# ✅ Com encapsulamento

Agora protegemos os atributos:

```java
public class Pessoa {

    private String nome;
    private int idade;

}
```

Agora ninguém consegue fazer:

```java
pessoa.idade = -20;
```

O Java nem permite esse acesso.

---

# 📥 Getter

Getter serve para **ler** um atributo privado.

Exemplo:

```java
public String getNome(){

    return this.nome;

}
```

Uso:

```java
System.out.println(pessoa.getNome());
```

Fluxo:

```text
Classe de fora

↓

getNome()

↓

Classe Pessoa

↓

return nome

↓

"Kaua"
```

---

# 📤 Setter

Setter serve para **alterar** um atributo privado.

Exemplo:

```java
public void setIdade(int idade){

    this.idade = idade;

}
```

Uso:

```java
pessoa.setIdade(18);
```

Agora quem altera a idade é o próprio objeto.

---

# ⭐ A maior vantagem do Setter

Podemos validar antes de alterar.

Exemplo:

```java
public void setIdade(int idade){

    if(idade >= 0){

        this.idade = idade;

    }

}
```

Agora:

```java
pessoa.setIdade(-50);
```

Não altera a idade.

O objeto continua protegido.

---

# 🔍 Onde está o encapsulamento?

Observe esta classe:

```java
public class Pessoa {

    private String nome;
    private int idade;

    public String getNome(){

        return nome;

    }

    public void setIdade(int idade){

        if(idade >= 0){

            this.idade = idade;

        }

    }

}
```

Perceba:

* Os atributos estão escondidos (`private`).
* O acesso acontece apenas pelos métodos públicos.

Isso é encapsulamento.

---

# 🎯 Como funciona na prática

Sem encapsulamento:

```text
Programa

↓

idade = -30

↓

Objeto aceita qualquer valor
```

Com encapsulamento:

```text
Programa

↓

setIdade(-30)

↓

Objeto verifica

↓

É válido?

├── Sim → altera
└── Não → rejeita
```

---

# 💡 Analogia: Conta bancária

Imagine uma conta no banco.

Você não faz:

```text
saldo = 1000000
```

diretamente.

Você usa operações como:

* Depositar
* Sacar
* Transferir

Esses métodos verificam se a operação é válida.

Por exemplo, o banco pode impedir um saque maior que o saldo.

O mesmo acontece com um objeto em Java.

---

# 📌 Benefícios do Encapsulamento

✅ Protege os dados.

✅ Evita alterações inválidas.

✅ Facilita a manutenção do código.

✅ Torna o sistema mais seguro.

✅ Organiza melhor a lógica da aplicação.

---

# 🧠 Regra prática

Sempre que criar uma classe, pense:

1. Os atributos devem ser `private`.
2. Crie getters apenas para os dados que podem ser lidos.
3. Crie setters apenas para os dados que realmente podem ser alterados.
4. Sempre valide as informações dentro dos setters quando necessário.

---

# 📖 Resumo

| Conceito           | Explicação                                       |
| ------------------ | ------------------------------------------------ |
| Encapsulamento     | Proteger os dados do objeto.                     |
| `private`          | Esconde os atributos.                            |
| Getter             | Permite ler um atributo.                         |
| Setter             | Permite alterar um atributo de forma controlada. |
| Principal vantagem | Evitar que o objeto fique em um estado inválido. |

---

# 🚀 Exemplo usando sua classe

```java
Caracteries female = new Caracteries("Maria", 12);
```

Ler o nome:

```java
System.out.println(female.getNome());
```

Alterar a idade:

```java
female.setIdade(13);
```

Nesse caso, o método `setIdade()` pode verificar se a idade é válida antes de alterar o atributo, mantendo o objeto protegido.

> ⭐ **Resumo em uma frase:** Encapsulamento é esconder os atributos de uma classe e permitir o acesso a eles apenas por meio de métodos controlados, garantindo que o objeto sempre permaneça consistente.
