# Anotações iniciais — Spring Boot

## 1. Dependências do projeto

Durante a criação do projeto Spring Boot, foram adicionadas as seguintes dependências:

- **Spring Boot DevTools:** oferece recursos para facilitar o desenvolvimento, como reinicialização automática da aplicação e LiveReload.
- **Spring Web:** permite desenvolver aplicações web e APIs REST utilizando Spring MVC. Utiliza o Apache Tomcat como servidor embarcado padrão.
- **Lombok:** biblioteca que reduz código repetitivo (*boilerplate*), gerando recursos como getters, setters e construtores por meio de anotações.

### pom.xml

O arquivo `pom.xml` é responsável por gerenciar as configurações e dependências de um projeto Maven.

Por meio dele, podemos adicionar, remover e configurar bibliotecas utilizadas no projeto.

## 2. Estrutura do projeto

O desenvolvimento acontece principalmente dentro da pasta `src`.

Ela possui duas pastas importantes:

- **main:** contém o código principal da aplicação.
- **test:** contém os testes automatizados, como os testes unitários.

Dentro de `src/main`, encontramos:

- **java:** contém as classes e os códigos Java da aplicação.
- **resources:** armazena arquivos de configuração, templates e recursos estáticos, como CSS e JavaScript.

### application.properties

Arquivo utilizado para configurar propriedades da aplicação.

Exemplo:

```properties
spring.application.name=first-spring-app
```

Também podemos alterar a porta do servidor:

```properties
server.port=8081
```

Por padrão, o Spring Boot utiliza a porta 8080.

## 3. Classe principal da aplicação

A classe principal é responsável por iniciar a aplicação Spring Boot.

Exemplo:

```java
package com.kaua.first_spring_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstSpringAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            FirstSpringAppApplication.class, args
        );
    }
}
```

### @SpringBootApplication

É a anotação principal do Spring Boot. Ela reúne três funcionalidades:

- **@Configuration:** indica que a classe pode fornecer configurações para o contexto do Spring.
- **@EnableAutoConfiguration:** permite que o Spring Boot configure automaticamente componentes com base nas dependências e configurações do projeto.
- **@ComponentScan:** permite que o Spring procure componentes, como controllers e services, nos pacotes correspondentes.

## 4. Controllers e APIs REST

O Controller é responsável por receber as requisições HTTP e encaminhá-las para as partes responsáveis pelo processamento da aplicação.

### @RestController

Indica que uma classe atua como um controller REST.

Combina as funcionalidades de:

- `@Controller`
- `@ResponseBody`

Assim, os retornos dos métodos são enviados diretamente na resposta HTTP, geralmente como JSON ou texto.

### @RequestMapping

Define uma rota ou um mapeamento para receber requisições HTTP.

Exemplo:

```java
//@RequestMapping("/hello")
```

Nesse caso, a classe ou método poderá atender requisições associadas ao caminho `/hello`.

## 5. APIs Stateless e Stateful

### Stateless

Uma API Stateless não mantém o estado da comunicação entre requisições.

Cada requisição deve trazer as informações necessárias para ser processada, sem depender de um estado armazenado da requisição anterior.

### Stateful

Uma aplicação Stateful mantém informações de estado entre requisições.

Um exemplo é uma aplicação que mantém uma sessão autenticada do usuário no servidor.

**Importante:** uma API REST é projetada seguindo o princípio de comunicação Stateless, embora uma aplicação possa utilizar mecanismos externos para armazenar sessões ou outros estados.

## 6. Services e regras de negócio

A camada Service geralmente contém a lógica de negócio da aplicação.

É nela que ficam as regras que determinam como as funcionalidades devem funcionar.

O fluxo básico é:

1. O Controller recebe a requisição.
2. O Controller encaminha o processamento para o Service.
3. O Service executa as regras de negócio.
4. O resultado retorna ao Controller.
5. O Controller responde ao cliente.

### @Service

Indica ao Spring que uma classe representa um componente da camada de serviço.

O Spring passa a gerenciar essa classe, permitindo sua utilização por injeção de dependências.

## 7. Injeção de dependências

A injeção de dependências permite que o Spring forneça automaticamente os objetos necessários para o funcionamento de uma classe.

### @Autowired

Pode ser utilizada para solicitar ao Spring a injeção de uma dependência.

Entretanto, a injeção pelo construtor costuma ser recomendada por facilitar testes e deixar as dependências explícitas.

## 8. Configuration e Bean

### @Configuration

Indica que uma classe possui métodos responsáveis por fornecer configurações ao contexto do Spring.

### @Bean

Indica que o retorno de um método deve ser registrado e gerenciado como um Bean pelo Spring.

É útil quando precisamos registrar objetos de classes que não possuem anotações como `@Component` ou `@Service`.

## 9. Requisições HTTP

### @PostMapping

Mapeia requisições HTTP do tipo POST.

Exemplo:

```java
@PostMapping("/{id}")
public String postHelloPost(
    @PathVariable("id") String id,
    @RequestBody User body
) {
    return "Hello Post! " + body.getName() + id;
}
```

### @PathVariable

Captura valores presentes no caminho da URL.

Exemplo:

```java
@GetMapping("/{id}")
public String buscarUsuario(@PathVariable String id) {
    return "Usuário: " + id;
}
```

Para uma requisição `/usuarios/10`, o valor capturado será `10`.

### @RequestBody

Recebe os dados enviados no corpo da requisição HTTP e os converte para um objeto Java compatível.

É bastante utilizado em requisições POST e PUT.

### @RequestParam

Captura parâmetros enviados na URL, geralmente depois do caractere `?`.

Exemplo:

```java
@GetMapping("/usuarios")
public String buscar(@RequestParam String nome) {
    return "Nome: " + nome;
}
```

Uma requisição `/usuarios?nome=Kaua` envia o valor `Kaua` para o parâmetro `nome`.

## 10. Acesso à aplicação

Durante o desenvolvimento, podemos acessar a aplicação localmente pelo endereço:

`http://localhost:8080`

Caso a porta seja alterada no `application.properties`, devemos utilizar a nova porta no endereço.