# 📚 Condições em Java (`if`, `else if`, `else`)

## O que são condições?

Condições permitem que o programa tome decisões.

Toda condição retorna um valor booleano:

* `true` → verdadeiro
* `false` → falso

Exemplo:

```java
idade >= 18
```

---

# 📌 Estrutura do `if`

Executa um bloco somente se a condição for verdadeira.

```java
if (idade >= 18) {
    System.out.println("Pode dirigir");
}
```

---

# 📌 Estrutura do `else`

Executa quando a condição do `if` for falsa.

```java
if (idade >= 18) {
    System.out.println("Pode dirigir");
} else {
    System.out.println("Não pode dirigir");
}
```

---

# 📌 Estrutura do `else if`

Permite testar uma nova condição caso a primeira seja falsa.

```java
if (idade >= 18) {

} else if (idade >= 16) {

} else {

}
```

> O Java verifica as condições de cima para baixo e executa apenas o primeiro bloco verdadeiro.

---

# 📌 Operadores relacionais

| Operador | Significado    |
| -------- | -------------- |
| `>`      | Maior que      |
| `<`      | Menor que      |
| `>=`     | Maior ou igual |
| `<=`     | Menor ou igual |
| `==`     | Igual          |
| `!=`     | Diferente      |

Todos retornam `true` ou `false`.

---

# 📌 Operadores lógicos

## `&&` (E)

As duas condições precisam ser verdadeiras.

```java
idade >= 16 && emancipado
```

---

## `||` (OU)

Basta uma condição ser verdadeira.

```java
idade >= 18 || emancipado
```

---

## `!` (NÃO)

Inverte o valor booleano.

```java
!true   // false
!false  // true
```

---

# 📌 Comparando Strings

Para comparar textos, utilize `equals()` ou `equalsIgnoreCase()`.

```java
input.next().equalsIgnoreCase("s")
```

* `"s"` → `true`
* `"S"` → `true`
* `"n"` → `false`

> Não utilize `==` para comparar Strings.

---

# 📌 Variável booleana

Uma variável `boolean` guarda apenas dois valores:

```java
true
false
```

Exemplo:

```java
boolean podeDirigir = idade >= 18;
```

---

# 📌 Operador Ternário

É uma forma resumida do `if` e `else`.

Sintaxe:

```java
condicao ? valorSeVerdadeiro : valorSeFalso;
```

Exemplo:

```java
String mensagem = podeDirigir
        ? "Pode dirigir"
        : "Não pode dirigir";
```

Equivale a:

```java
if (podeDirigir) {
    mensagem = "Pode dirigir";
} else {
    mensagem = "Não pode dirigir";
}
```

---

# 📝 Resumo da aula

✅ `if` → executa um bloco se a condição for verdadeira.

✅ `else` → executa quando a condição for falsa.

✅ `else if` → testa uma nova condição.

✅ Operadores relacionais retornam `true` ou `false`.

✅ `&&` significa **E**.

✅ `||` significa **OU**.

✅ `!` inverte um valor booleano.

✅ `equalsIgnoreCase()` compara Strings ignorando letras maiúsculas e minúsculas.

✅ O operador ternário é uma forma mais curta de escrever um `if` com `else`.
