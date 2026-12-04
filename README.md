# ServerRest-java-restassured-cucumber-t
ServerRest-java-restassured-cucumber Projeto de automação de testes de API e UI em Java com Maven, Cucumber, JUnit, RestAssured e Selenium. O objetivo foi criar uma estrutura de testes automatizados, com cenários em Gherkin, validação de payloads e execução em pipeline via GitHub Actions.

## Pré-requisitos

- Java 17 e Maven 3.8 ou superior.
- Google Chrome ou Chromium e um ChromeDriver compatível no PATH (ou acesso à internet para o Selenium Manager).
- Acesso à API `https://serverest.dev` e à interface `https://front.serverest.dev`.

## Execução

```bash
mvn test
```

Os cenários verificam o status e a estrutura da resposta de listagem de usuários e a disponibilidade dos campos do formulário de login. Eles não alteram dados. A interface é executada em modo headless.

Para executar apenas uma área ou apontar para outras instâncias:

```bash
mvn test -Dcucumber.filter.tags="@api" -Dapi.baseUrl=https://serverest.dev
mvn test -Dcucumber.filter.tags="@ui" -Dui.baseUrl=https://front.serverest.dev
```

As URLs devem ser informadas sem barra final. Os relatórios Cucumber são gerados em `target/cucumber-report.html` e `target/cucumber.json`. O workflow GitHub Actions executa ambos os cenários em pushes, pull requests e execuções manuais; como usa os serviços públicos, depende da disponibilidade deles.
