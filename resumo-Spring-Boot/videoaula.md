# 🌱 Spring Boot — Fundamentos

> Meu resumo de estudos sobre Spring Boot, baseado na aula para iniciantes da Fernanda Kipper.

---

# 📌 1. O que é Spring Boot?

O **Spring Boot** é uma ferramenta/framework do ecossistema Spring que facilita a criação de aplicações Java.

Ele é muito utilizado para criar:

* APIs REST
* Back-end
* aplicações Web
* sistemas que se comunicam através de HTTP

A ideia principal é:

> **Spring Boot facilita a configuração e o desenvolvimento de aplicações Java.**

Em vez de precisarmos configurar tudo manualmente, o Spring Boot consegue fazer várias configurações automaticamente.

---

# 📦 2. Dependências

Ao criar o projeto, adicionamos algumas dependências.

## Spring Boot DevTools

**DevTools** fornece ferramentas para facilitar o desenvolvimento.

Entre elas:

* reinicialização rápida da aplicação
* LiveReload
* configurações voltadas para desenvolvimento

É uma dependência para deixar o processo de desenvolvimento mais confortável.

---

## Spring Web

É a dependência usada para construir aplicações Web e principalmente **APIs REST** utilizando o Spring MVC.

Ela também utiliza o **Apache Tomcat** como servidor embutido por padrão.

Isso significa que normalmente não precisamos instalar e configurar um servidor Tomcat separadamente.

---

## Lombok

O **Lombok** é uma biblioteca Java que ajuda a reduzir código repetitivo.

Por exemplo, uma classe pode precisar de:

* getters
* setters
* construtores
* `toString()`

O Lombok pode gerar parte disso através de anotações.

Exemplo:

```java
@Getter
@Setter
public class User {

    private String name;
    private int age;
}
```

Sem Lombok, precisaríamos escrever os getters e setters manualmente.

> ⚠️ Importante: Lombok não é exclusivo do Spring Boot. É uma biblioteca Java que pode ser usada em outros projetos.

---

# 📄 3. pom.xml

O arquivo:

```text
pom.xml
```

é o arquivo de configuração do **Maven**.

No projeto Spring Boot, ele é muito importante porque nele ficam as dependências e várias configurações do projeto.

Exemplo:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

Isso diz ao Maven:

> "Meu projeto precisa dessa dependência."

Então podemos pensar:

```text
pom.xml
     ↓
Dependências + configurações do Maven
     ↓
Projeto Spring Boot
```

### 🧠 Como lembrar?

**pom.xml = arquivo onde o Maven sabe do que o projeto precisa.**

---

# 📁 4. Estrutura do projeto

Normalmente trabalharemos principalmente dentro de:

```text
src/
```

Dentro dela temos:

```text
src
├── main
└── test
```

---

## 🧪 src/test

É onde ficam os testes automatizados da aplicação.

Exemplo:

```text
src/test/java
```

Podemos colocar testes unitários e outros testes automatizados.

---

# 🚀 5. src/main

É onde fica o código principal da aplicação.

Normalmente temos:

```text
src/main
├── java
└── resources
```

---

## ☕ src/main/java

É onde fica o código Java da aplicação.

Por exemplo:

```text
src/main/java
└── com.kaua.first_spring_app
    ├── FirstSpringAppApplication.java
    ├── controller
    ├── service
    └── ...
```

---

## 📚 src/main/resources

É onde ficam recursos e configurações da aplicação.

Por exemplo:

```text
application.properties
```

Também podem existir arquivos estáticos e templates, dependendo do tipo de aplicação.

---

# ⚙️ 6. application.properties

Um dos arquivos mais importantes no início do projeto.

Exemplo:

```properties
spring.application.name=first-spring-app
```

Aqui definimos configurações da aplicação.

Também podemos alterar a porta:

```properties
server.port=8081
```

Assim, em vez de:

```text
localhost:8080
```

a aplicação ficará disponível em:

```text
localhost:8081
```

O `application.properties` pode conter diversas configurações da aplicação.

---

# 🚪 7. Classe principal do Spring Boot

Um projeto Spring Boot possui uma classe principal parecida com:

```java
package com.kaua.first_spring_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstSpringAppApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            FirstSpringAppApplication.class,
            args
        );
    }
}
```

Essa classe é responsável por iniciar a aplicação.

A parte mais importante é:

```java
@SpringBootApplication
```

---

# ⭐ 8. @SpringBootApplication

Essa anotação é uma das principais do Spring Boot.

Ela combina principalmente três funcionalidades:

```text
@SpringBootApplication
        │
        ├── @Configuration
        ├── @EnableAutoConfiguration
        └── @ComponentScan
```

---

## @Configuration

Indica que a classe pode ser utilizada como uma classe de configuração do Spring.

Ela pode possuir métodos que definem **Beans**.

---

## @EnableAutoConfiguration

Permite que o Spring Boot faça várias configurações automaticamente com base nas dependências e configurações do projeto.

Por exemplo:

Se adicionamos Spring Web, o Spring Boot consegue configurar várias coisas necessárias para uma aplicação Web.

---

## @ComponentScan

Indica ao Spring para procurar componentes dentro dos pacotes da aplicação.

Por exemplo:

```java
@Service
public class UserService {
}
```

O Spring precisa encontrar essa classe para poder gerenciá-la.

O `@ComponentScan` ajuda nesse processo.

---

# 🧠 Resumindo

```text
@SpringBootApplication
        ↓
Configuração
        ↓
Auto configuração
        ↓
Procura componentes
        ↓
Aplicação iniciada
```

---

# 🌐 9. Controller

O **Controller** é responsável por receber requisições HTTP.

Podemos pensar nele como uma "porta de entrada" da nossa API.

Exemplo:

```java
@RestController
public class HelloWorldController {

}
```

---

# ⭐ @RestController

Essa anotação indica que a classe será um Controller REST.

Ela combina funcionalidades equivalentes a:

```text
@Controller
+
@ResponseBody
```

O resultado é que os métodos do controller podem retornar dados diretamente na resposta HTTP.

Exemplo:

```java
@RestController
public class HelloWorldController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }
}
```

Quando acessamos:

```text
GET /hello
```

podemos receber:

```text
Hello World!
```

---

# 🛣️ 10. @RequestMapping

O `@RequestMapping` permite definir um caminho que será utilizado pelas requisições.

Exemplo:

```java
@RequestMapping("/hello")
```

Podemos colocar no controller:

```java
@RestController
@RequestMapping("/hello")
public class HelloWorldController {

}
```

Agora os endpoints dentro dele podem começar com:

```text
/hello
```

---

# 💻 11. localhost:8080

Por padrão, uma aplicação Spring Boot Web costuma iniciar na porta:

```text
8080
```

Então podemos acessar:

```text
http://localhost:8080
```

### O que significa?

```text
localhost
   ↓
Seu próprio computador

8080
   ↓
Porta onde a aplicação está rodando
```

---

# 🔄 12. API Stateless x Stateful

## Stateless

Uma API **stateless** não depende de guardar o estado da requisição anterior no servidor para conseguir processar a próxima.

Cada requisição deve carregar as informações necessárias para ser processada.

Exemplo simplificado:

```text
Requisição 1 → informações necessárias
Requisição 2 → informações necessárias
Requisição 3 → informações necessárias
```

O servidor não precisa depender de uma memória de sessão para saber o que aconteceu anteriormente.

---

## Stateful

Uma aplicação **stateful** mantém informações relacionadas ao estado do cliente entre requisições.

Exemplo:

```text
Cliente faz login
       ↓
Servidor mantém uma sessão
       ↓
Próximas requisições podem utilizar essa sessão
```

⚠️ O exemplo de "não precisar fazer login novamente" depende de como a autenticação foi implementada. O conceito importante é:

> **Stateless → cada requisição é independente.**

> **Stateful → existe estado mantido entre requisições.**

---

# 🧠 13. Service

Uma aplicação não deve colocar toda a lógica dentro do Controller.

Por isso normalmente temos uma camada chamada:

```text
Service
```

O **Service** geralmente concentra as regras de negócio da aplicação.

Exemplo:

Imagine uma loja.

O Controller recebe:

```text
"Quero comprar o produto X"
```

Mas quem decide:

* verificar estoque
* calcular desconto
* calcular preço
* validar regras

pode ser o Service.

Fluxo:

```text
Cliente
   ↓
Controller
   ↓
Service
   ↓
Repository / Banco de dados
```

---

# ⭐ @Service

Usamos:

```java
@Service
public class UserService {

}
```

para indicar ao Spring que essa classe é um componente de serviço que deve ser gerenciado pelo Spring.

---

# 💉 14. Injeção de dependência

Uma das ideias mais importantes do Spring é a **Injeção de Dependência**.

Imagine:

```java
public class UserController {

    private UserService service;

}
```

O Controller precisa de um `UserService`.

Em vez de criar manualmente:

```java
UserService service = new UserService();
```

o Spring pode fornecer esse objeto.

Isso é **injeção de dependência**.

---

# @Autowired

Uma das formas tradicionais de pedir ao Spring para realizar a injeção é:

```java
@Autowired
private UserService service;
```

O Spring encontra um `UserService` gerenciado por ele e injeta nesse atributo.

⚠️ Em projetos modernos, é comum preferir **injeção pelo construtor** em vez de usar `@Autowired` diretamente no atributo.

Exemplo:

```java
@RestController
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }
}
```

Isso também é injeção de dependência.

---

# 🫘 15. Bean

Um **Bean** é um objeto que é gerenciado pelo Spring.

Essa é uma das ideias fundamentais para entender o Spring.

Imagine:

```text
Spring Container
       │
       ├── UserService
       ├── UserController
       └── OutroBean
```

O Spring cria e gerencia esses objetos.

---

# ⚙️ 16. @Configuration

Podemos criar uma classe de configuração:

```java
@Configuration
public class AppConfig {

}
```

Ela pode definir Beans manualmente.

---

# 🫘 17. @Bean

Dentro de uma classe `@Configuration`, podemos utilizar:

```java
@Bean
public UserService userService() {
    return new UserService();
}
```

Agora o objeto retornado por esse método será registrado como um Bean no contexto do Spring.

Isso é especialmente útil quando queremos que o Spring gerencie uma classe/objeto que não está sendo registrado automaticamente através das anotações de componente.

---

# 📬 18. POST

Além de receber requisições GET, uma API pode receber requisições POST.

Usamos:

```java
@PostMapping
```

Por exemplo:

```java
@PostMapping("/{id}")
public String postHelloPost(
        @PathVariable("id") String id,
        @RequestBody User body
) {

    return "Hello Post!" + body.getName() + id;
}
```

Aqui temos vários conceitos juntos.

---

# 🛣️ @PostMapping("/{id}")

Indica que esse método responde a uma requisição:

```text
POST /algum-valor
```

Por exemplo:

```text
POST /123
```

O `{id}` é uma variável dentro da URL.

---

# 🔗 @PathVariable

```java
@PathVariable("id") String id
```

Pega o valor que veio na URL.

Se a requisição for:

```text
POST /123
```

então:

```java
id = "123"
```

---

# 📦 @RequestBody

```java
@RequestBody User body
```

Indica que o corpo da requisição será convertido para um objeto `User`.

Por exemplo, o cliente pode enviar JSON:

```json
{
    "name": "Kaua",
    "age": 16
}
```

O Spring pode transformar esse JSON em um objeto Java:

```java
User body
```

Então podemos fazer:

```java
body.getName()
```

e obter:

```text
Kaua
```

---

# 🔍 @RequestParam

O `@RequestParam` é utilizado para pegar parâmetros enviados na URL.

Exemplo:

```text
GET /users?name=Kaua
```

Podemos receber:

```java
@GetMapping("/users")
public String getUser(
        @RequestParam String name
) {

    return name;
}
```

Nesse caso:

```text
?name=Kaua
```

vira:

```java
name = "Kaua"
```

---

# 🆚 PathVariable x RequestParam x RequestBody

Essa diferença é MUITO importante.

### @PathVariable

Valor está no caminho:

```text
/users/10
```

```java
@PathVariable int id
```

---

### @RequestParam

Valor está nos parâmetros da URL:

```text
/users?id=10
```

```java
@RequestParam int id
```

---

### @RequestBody

Valor está no corpo da requisição:

```json
{
    "name": "Kaua"
}
```

```java
@RequestBody User user
```

### 🧠 Como lembrar?

```text
@PathVariable
→ está no CAMINHO

@RequestParam
→ está no PARÂMETRO

@RequestBody
→ está no CORPO
```

---

# 🔥 19. Fluxo básico de uma API Spring Boot

Uma forma muito importante de enxergar o Spring Boot é:

```text
              HTTP
               ↓
            CLIENTE
               ↓
          CONTROLLER
               ↓
            SERVICE
               ↓
          REPOSITORY
               ↓
           DATABASE
```

E na volta:

```text
DATABASE
   ↓
REPOSITORY
   ↓
SERVICE
   ↓
CONTROLLER
   ↓
HTTP RESPONSE
   ↓
CLIENTE
```

---

# 🧠 20. O que você realmente precisa entender agora

Como você está começando, não precisa decorar todas as anotações.

Priorize entender:

### ⭐ Essenciais

* Spring Boot
* Maven
* `pom.xml`
* `src/main`
* `src/test`
* `application.properties`
* `@SpringBootApplication`
* `@RestController`
* `@GetMapping`
* `@PostMapping`
* `@RequestMapping`
* `@PathVariable`
* `@RequestParam`
* `@RequestBody`
* `@Service`
* Injeção de dependência
* Bean
* `@Configuration`
* `@Bean`

### 🧠 Ideia principal

Você precisa começar a enxergar:

```text
Spring Boot
   ↓
cria/configura a aplicação
   ↓
Controller
   ↓
recebe requisição
   ↓
Service
   ↓
processa regra de negócio
   ↓
Repository
   ↓
acessa dados
```

Isso é mais importante agora do que decorar cada anotação.
