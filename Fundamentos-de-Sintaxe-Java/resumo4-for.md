# 📚 Estrutura de Repetição `for` em Java

## O que é o `for`?

O `for` é uma **estrutura de repetição** utilizada quando sabemos **quantas vezes** uma ação deve ser executada.

Em vez de repetir o mesmo código várias vezes, usamos o `for` para automatizar essa repetição.

### Exemplo sem `for`

```java
System.out.println("Olá");
System.out.println("Olá");
System.out.println("Olá");
System.out.println("Olá");
System.out.println("Olá");
```

### Exemplo com `for`

```java
for (int i = 0; i < 5; i++) {
    System.out.println("Olá");
}
```

Resultado:

```text
Olá
Olá
Olá
Olá
Olá
```

---

# 📌 Sintaxe

```java
for (inicialização; condição; incremento) {

    // Código que será repetido

}
```

O `for` possui **3 partes principais**:

```text
1️⃣ Inicialização
2️⃣ Condição
3️⃣ Incremento
```

---

# 📌 Entendendo cada parte

## 1. Inicialização

É onde criamos a variável de controle.

```java
int i = 0;
```

Nesse exemplo:

* `i` é o contador.
* O laço começa em **0**.

---

## 2. Condição

Enquanto a condição for verdadeira, o `for` continuará executando.

```java
i < 5
```

Quando essa condição se tornar falsa, o laço será encerrado.

---

## 3. Incremento

Após cada repetição, o valor da variável é atualizado.

```java
i++
```

Equivale a:

```java
i = i + 1;
```

---

# 📌 Fluxo de execução

Exemplo:

```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
```

O Java executa nesta ordem:

```text
1. Cria i = 0

↓

2. Verifica a condição

↓

3. Executa o código

↓

4. Incrementa i

↓

5. Volta para a condição
```

Resultado:

```text
0
1
2
3
4
```

---

# 📌 Começando em outro número

O contador não precisa começar em zero.

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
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

# 📌 Contagem regressiva

Também é possível diminuir o contador.

```java
for (int i = 10; i >= 1; i--) {
    System.out.println(i);
}
```

Resultado:

```text
10
9
8
7
6
5
4
3
2
1
```

---

# 📌 Incrementando de 2 em 2

```java
for (int i = 0; i <= 10; i += 2) {
    System.out.println(i);
}
```

Resultado:

```text
0
2
4
6
8
10
```

`i += 2` significa:

```java
i = i + 2;
```

---

# 📌 Diminuindo de 5 em 5

```java
for (int i = 20; i >= 0; i -= 5) {
    System.out.println(i);
}
```

Resultado:

```text
20
15
10
5
0
```

---

# 📌 Variável `i`

A variável `i` normalmente representa **índice** (*index*).

É apenas uma convenção.

Também poderia ser:

```java
int contador = 0;
```

ou

```java
int numero = 0;
```

Mas a maioria dos programadores utiliza `i` em estruturas de repetição simples.

---

# 📌 Quando usar o `for`?

Use quando souber exatamente quantas vezes deseja repetir uma ação.

Exemplos:

* Imprimir números de 1 a 100.
* Exibir uma tabuada.
* Percorrer um vetor ou lista.
* Contar votos.
* Processar uma quantidade fixa de dados.

---

# 📌 Quando NÃO usar?

Quando não souber quantas vezes a repetição acontecerá.

Exemplo:

```text
Continuar pedindo a senha até o usuário acertar.
```

Nesse caso, normalmente utiliza-se o `while`.

---

# 📌 Erros mais comuns

## Esquecer o incremento

```java
for (int i = 0; i < 5;) {

}
```

⚠️ O valor de `i` nunca muda.

Resultado:

* Loop infinito.

---

## Condição incorreta

```java
for (int i = 0; i > 5; i++) {

}
```

A condição já começa falsa.

Resultado:

O laço nunca será executado.

---

## Esquecer as chaves

```java
for (int i = 0; i < 5; i++)
    System.out.println(i);
```

Funciona, porém apenas a primeira instrução pertence ao `for`.

**Boa prática:** sempre utilizar `{}`.

---

# 📌 Dicas para interpretar um `for`

Sempre responda estas três perguntas:

### 1. Onde começa?

```java
int i = 0;
```

Resposta:

> Começa em **0**.

---

### 2. Quando termina?

```java
i < 5
```

Resposta:

> Quando `i` deixar de ser menor que **5**.

---

### 3. Como avança?

```java
i++
```

Resposta:

> Aumenta **1** a cada repetição.

---

# 📌 Exemplos práticos

## Imprimir de 1 a 10

```java
for (int i = 1; i <= 10; i++) {
    System.out.println(i);
}
```

---

## Imprimir apenas números pares

```java
for (int i = 2; i <= 20; i += 2) {
    System.out.println(i);
}
```

---

## Contagem regressiva

```java
for (int i = 5; i >= 1; i--) {
    System.out.println(i);
}
```

---

# 📝 Resumo

✅ O `for` é utilizado para repetir um bloco de código.

✅ Possui três partes:

* Inicialização
* Condição
* Incremento

**Sintaxe:**

```java
for (inicialização; condição; incremento) {

}
```

✅ O laço continua executando enquanto a condição for verdadeira.

✅ `i++` aumenta 1.

✅ `i--` diminui 1.

✅ `i += 2` aumenta de 2 em 2.

✅ `i -= 5` diminui de 5 em 5.

✅ Utilize `for` quando souber quantas repetições serão necessárias.

---

# 💡 Macete para nunca esquecer

Sempre leia um `for` da seguinte forma:

```text
Começa em...

↓

Enquanto...

↓

Avança...
```

Exemplo:

```java
for (int i = 1; i <= 10; i++)
```

Lê-se:

> Comece em **1**, enquanto `i` for **menor ou igual a 10**, aumente **1** a cada repetição.
