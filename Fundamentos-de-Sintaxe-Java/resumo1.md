# 📚 Fundamentos da Sintaxe da Linguagem Java

## Aula 1 — Trabalhando com Operadores Aritméticos

---

# 📌 Convenção de nomes

### Métodos

Em Java, os métodos seguem o padrão **camelCase**:

* Começam com **letra minúscula**.
* Se o nome for composto, cada nova palavra começa com **letra maiúscula**.

**Exemplos:**

```java
calcularMedia();
buscarUsuario();
imprimirMensagem();
```

---

# 📌 Imports

Para utilizar classes de outros pacotes, utilizamos o `import`.

### Importando tudo de um pacote

```java
import java.util.*;
```

Esse import permite utilizar qualquer classe do pacote `java.util`.

> ⚠️ Boa prática: evitar usar `*`, pois deixa o código menos organizado.

O recomendado é importar apenas o que será utilizado.

Exemplo:

```java
import java.util.Scanner;
```

---

# 📌 Classe Scanner

A classe `Scanner` permite ler dados digitados pelo usuário.

Criando um Scanner:

```java
Scanner scanner = new Scanner(System.in);
```

Lendo um número inteiro:

```java
int idade = scanner.nextInt();
```

Outros métodos bastante utilizados:

| Método         | Tipo lido     |
| -------------- | ------------- |
| `nextInt()`    | Inteiro       |
| `nextDouble()` | Decimal       |
| `next()`       | Uma palavra   |
| `nextLine()`   | Linha inteira |

---

# 📌 Palavra-chave `var`

O `var` permite que o Java descubra automaticamente o tipo da variável.

Exemplo:

```java
var nome = "Kauã";
```

O Java entende que `nome` é do tipo `String`.

Outro exemplo:

```java
var idade = 18;
```

O Java entende que `idade` é um `int`.

Depois que o tipo é definido, ele **não pode mudar**.

Exemplo:

```java
var idade = 18;

idade = "vinte";
```

❌ Erro!

O Java já definiu que `idade` é um inteiro.

Também não é possível fazer:

```java
var semTipo;
```

Toda variável declarada com `var` precisa ser inicializada.

---

# 📌 Constantes (`final`)

Constantes armazenam valores que **não podem ser alterados**.

Exemplo:

```java
private static final String WELCOME_MESSAGE = "Olá, informe seu nome";
```

### Boas práticas

* Utilizar `final`.
* Nome em letras maiúsculas.
* Separar palavras com `_`.

Exemplo:

```java
MAX_VALUE
PI
WELCOME_MESSAGE
```

---

# Aula 2 — Trabalhando com Operadores

## 📌 Classe `Math`

### Raiz quadrada

```java
Math.sqrt(81);
```

Resultado:

```text
9.0
```

---

### Potência

```java
Math.pow(5, 3);
```

Lê-se:

> 5 elevado à terceira potência.

Resultado:

```text
125.0
```

---

# 📌 Operadores de incremento e decremento

## Pré-incremento (`++valor`)

Primeiro aumenta o valor e depois utiliza.

```java
int valor = 50;

System.out.println(++valor);
System.out.println(valor);
```

Resultado:

```text
51
51
```

---

## Pós-incremento (`valor++`)

Primeiro utiliza o valor atual e só depois incrementa.

```java
int valor = 50;

System.out.println(valor++);
System.out.println(valor);
```

Resultado:

```text
50
51
```

---

## Pré-decremento (`--valor`)

Primeiro diminui e depois utiliza.

```java
System.out.println(--valor);
```

---

## Pós-decremento (`valor--`)

Primeiro utiliza e depois diminui.

```java
System.out.println(valor--);
```

---

# 📌 Expressões com incremento

Exemplo:

```java
System.out.println(10 + valor++);
```

Se:

```java
valor = 50;
```

O Java faz:

1. Soma `10 + 50`
2. Exibe `60`
3. Depois incrementa `valor` para `51`

Na próxima linha:

```java
System.out.println(valor);
```

Resultado:

```text
51
```

> 💡 O Java avalia as expressões da **esquerda para a direita**, executando cada operação em sequência.

---

# 📌 Classe `OffsetDateTime`

A classe `OffsetDateTime` representa uma data e hora com fuso horário.

Obter o ano atual:

```java
OffsetDateTime.now().getYear();
```

Explicando:

* `now()` → retorna a data e hora atuais.
* `getYear()` → retorna apenas o ano.

Exemplo:

```text
2026
```

---

# 📝 Resumo da aula

✅ Convenção `camelCase` para métodos.

✅ Importar apenas as classes necessárias.

✅ `Scanner` é usado para ler dados do usuário.

✅ `var` permite inferência de tipo, mas o tipo não pode mudar.

✅ `final` cria constantes.

✅ `Math.sqrt()` calcula a raiz quadrada.

✅ `Math.pow()` calcula potências.

✅ `++` incrementa e `--` decrementa valores.

* `++valor` → incrementa antes de usar.
* `valor++` → usa primeiro e incrementa depois.

✅ `OffsetDateTime.now().getYear()` retorna o ano atual.


