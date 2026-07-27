# 📚 Estruturas de Repetição: `while` e `do while`

## O que são estruturas de repetição?

As estruturas de repetição (ou **laços de repetição**) permitem executar um mesmo bloco de código várias vezes.

Em vez de escrever o mesmo comando repetidamente, usamos um laço para automatizar essa tarefa.

Exemplo sem repetição:

```java
System.out.println("Olá");
System.out.println("Olá");
System.out.println("Olá");
System.out.println("Olá");
```

Exemplo utilizando um laço:

```java
for (int i = 0; i < 4; i++) {
    System.out.println("Olá");
}
```

---

# 📌 Quando usar cada estrutura?

| Estrutura  | Quando usar                                                     |
| ---------- | --------------------------------------------------------------- |
| `for`      | Quando sabemos exatamente quantas vezes o código será repetido. |
| `while`    | Quando **não sabemos** quantas vezes será necessário repetir.   |
| `do while` | Quando o código **precisa executar pelo menos uma vez**.        |

---

# 📚 Estrutura `while`

## O que significa?

A palavra **while** significa:

> **Enquanto**

Ou seja:

> Enquanto uma condição for verdadeira, o código continuará sendo executado.

---

## Sintaxe

```java
while (condição) {

    // Código que será repetido

}
```

---

## Como funciona?

Exemplo:

```java
int numero = 1;

while (numero <= 5) {

    System.out.println(numero);

    numero++;

}
```

Fluxo de execução:

```text
numero = 1

↓

1 <= 5 ?

↓

Sim

↓

Executa o código

↓

numero++

↓

Volta para a condição
```

Resultado:

```text
1
2
3
4
5
```

---

# 📌 O `while` sempre verifica primeiro

O Java segue esta ordem:

```text
Verifica a condição

↓

Se for verdadeira

↓

Executa o código

↓

Atualiza a variável

↓

Volta para a condição
```

Se a condição começar falsa, o código **não será executado nenhuma vez**.

Exemplo:

```java
int numero = 10;

while (numero <= 5) {
    System.out.println(numero);
}
```

Resultado:

```text
(Nada será exibido)
```

---

# 📌 Exemplo prático: Sistema de Login

Imagine que você precisa pedir a senha até o usuário acertar.

Você não sabe se ele acertará na primeira tentativa ou na décima.

```java
Scanner input = new Scanner(System.in);

String senha = "";

while (!senha.equals("1234")) {

    System.out.print("Digite a senha: ");
    senha = input.nextLine();

}

System.out.println("Acesso liberado!");
```

Leitura da condição:

```java
while (!senha.equals("1234"))
```

Significa:

> Enquanto a senha for diferente de **1234**, continue repetindo.

---

# ⚠️ Cuidado com o Loop Infinito

Um erro muito comum é esquecer de atualizar a variável de controle.

Exemplo:

```java
int i = 1;

while (i <= 5) {

    System.out.println(i);

}
```

Resultado:

```text
1
1
1
1
1
1
...
```

Como `i` nunca aumenta, a condição sempre será verdadeira.

Isso é chamado de **Loop Infinito**.

A solução seria:

```java
i++;
```

---

# 📚 Estrutura `do while`

O `do while` é muito parecido com o `while`.

A diferença é que ele **sempre executa o código uma vez antes de verificar a condição**.

---

## Sintaxe

```java
do {

    // Código

} while (condição);
```

Observe que o `while` fica **no final**.

---

# 📌 Como funciona?

Exemplo:

```java
int numero = 1;

do {

    System.out.println(numero);

    numero++;

} while (numero <= 5);
```

Resultado:

```text
1
2
3
4
5
```

---

# 📌 A principal diferença

Imagine este código:

```java
int numero = 10;

while (numero <= 5) {

    System.out.println(numero);

}
```

Resultado:

```text
Nada acontece.
```

Agora usando `do while`:

```java
int numero = 10;

do {

    System.out.println(numero);

} while (numero <= 5);
```

Resultado:

```text
10
```

Mesmo com a condição falsa, o código foi executado uma vez.

---

# 📌 Comparação entre `while` e `do while`

## while

```text
Verifica

↓

Executa
```

Se a condição for falsa, não executa nenhuma vez.

---

## do while

```text
Executa

↓

Verifica
```

Sempre executa pelo menos uma vez.

---

# 🎮 Comparação com um jogo

Uma forma fácil de decorar:

## 🎮 `for`

Imagine que você possui **5 vidas**.

Você sabe exatamente quantas vezes poderá jogar.

➡️ Use **for**.

---

## 🎮 `while`

Imagine que o jogo diz:

> Continue jogando enquanto tiver vidas.

Você não sabe quantas fases conseguirá passar.

➡️ Use **while**.

---

## 🎮 `do while`

Agora imagine um jogo onde a **primeira fase é obrigatória**.

Você joga uma vez.

Depois o jogo pergunta:

> Deseja continuar?

Se responder **Sim**, joga novamente.

Se responder **Não**, o jogo termina.

➡️ Use **do while**.

---

# 📌 Quando usar cada um?

## Use `for`

Quando souber exatamente quantas repetições acontecerão.

Exemplos:

* Imprimir de 1 até 100.
* Fazer uma tabuada.
* Percorrer um vetor.
* Mostrar uma lista de alunos.

---

## Use `while`

Quando a repetição depende de uma condição.

Exemplos:

* Pedir senha até acertar.
* Continuar lendo dados até o usuário digitar "Sair".
* Esperar uma resposta válida.

---

## Use `do while`

Quando o código precisa executar pelo menos uma vez.

Exemplos:

* Exibir um menu.
* Perguntar o nome do usuário.
* Mostrar opções antes de perguntar se deseja continuar.

---

# 📊 Comparação Final

| Estrutura  | Verifica antes? | Executa pelo menos uma vez? | Melhor uso                                         |
| ---------- | --------------- | --------------------------- | -------------------------------------------------- |
| `for`      | ✅ Sim           | ❌ Não                       | Quando sabemos o número de repetições.             |
| `while`    | ✅ Sim           | ❌ Não                       | Quando a repetição depende de uma condição.        |
| `do while` | ❌ Não           | ✅ Sim                       | Quando o código precisa executar ao menos uma vez. |

---

# 📝 Resumo

✅ `while` significa **Enquanto**.

✅ O `while` verifica a condição antes de executar.

✅ O `do while` executa primeiro e verifica depois.

✅ O `do while` sempre executa pelo menos uma vez.

✅ Atualize sempre a variável de controle para evitar **loops infinitos**.

---

# 💡 Macete para nunca esquecer

Sempre faça estas perguntas:

### 🤔 Sei quantas vezes vai repetir?

➡️ **for**

---

### 🤔 Não sei quantas vezes?

➡️ **while**

---

### 🤔 Precisa executar pelo menos uma vez?

➡️ **do while**

---

# 🎯 Frase para decorar

```text
for → Sei quantas vezes.

while → Enquanto a condição for verdadeira.

do while → Executa primeiro, pergunta depois.
```
