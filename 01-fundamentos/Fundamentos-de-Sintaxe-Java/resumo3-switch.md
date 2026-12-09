# 📚 Switch Case em Java

## O que é?

O `switch` é uma estrutura de decisão usada para comparar um mesmo valor com várias opções.

É uma alternativa ao `if/else if` quando há muitos casos possíveis.

---

# 📌 Sintaxe antiga

```java
switch (opcao) {
    case 1:
        System.out.println("Domingo");
        break;

    case 2:
        System.out.println("Segunda");
        break;

    default:
        System.out.println("Inválido");
}
```

> O `break` interrompe o `switch`. Sem ele, o Java continua executando os próximos `case`.

---

# 📌 Sintaxe moderna (Java 14+)

```java
switch (opcao) {
    case 1 -> System.out.println("Domingo");
    case 2 -> System.out.println("Segunda");
    default -> System.out.println("Inválido");
}
```

> O operador `->` substitui o `break`.

---

# 📌 Vários casos no mesmo bloco

```java
case 1, 7 -> System.out.println("Fim de semana");
```

Equivale a:

```java
case 1:
case 7:
    System.out.println("Fim de semana");
    break;
```

---

# 📌 Switch como expressão

O `switch` também pode retornar um valor.

```java
var mensagem = switch (opcao) {
    case 1 -> "Domingo";
    case 2 -> "Segunda";
    default -> "Inválido";
};
```

---

# 📌 Blocos com `yield`

Quando um `case` possui várias linhas e o `switch` precisa retornar um valor, utiliza-se `yield`.

```java
case 1, 7 -> {
    var dia = opcao == 1 ? "Domingo" : "Sábado";
    yield "Hoje é " + dia;
}
```

> O `yield` devolve o valor do bloco para a variável.

---

# 📌 default

Executado quando nenhum `case` corresponde ao valor informado.

É equivalente ao `else` do `if`.

---

# 📝 Quando usar?

✅ `if` → Comparações (`>`, `<`, `>=`, `&&`, `||`).

✅ `switch` → Comparar um único valor com várias opções.

---

# 💡 Resumo

- `switch` compara um único valor.
- `case` representa cada opção.
- `default` é executado quando nenhuma opção corresponde.
- Na sintaxe antiga é necessário `break`.
- Na sintaxe moderna usa-se `->`.
- `yield` retorna um valor em blocos do `switch`.