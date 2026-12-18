# Como executar o projeto

## Pré-requisitos

| Ferramenta | Versão | Uso |
|---|---|---|
| Java (JDK) | 21 | Compilar e executar os testes |
| Maven | 3.9+ | Dependências e execução |
| Docker | opcional | Subir o SQL Server local (`compose.yaml`) |
| Allure CLI | opcional | Ver o relatório dos testes |

## 1. Clonar

```bash
git clone https://github.com/VanessaSantosQA/automacao-quitacao.git
cd automacao-quitacao
```

## 2. Configurar

As configurações ficam em `src/test/resources/config-<ambiente>.properties`.
O ambiente padrão é `test`. Para usar outro: `-Denv=hml` ou variável `ENV=hml`.

Ordem de prioridade de cada configuração:

1. Propriedade da JVM (`-Dbase.url=...`)
2. Variável de ambiente (`base.url` → `BASE_URL`)
3. Arquivo `config-<ambiente>.properties`

Dados sensíveis (banco, senhas) **nunca** vão para o repositório. Use variáveis de ambiente:

```bash
export DB_URL="jdbc:sqlserver://localhost:1433;databaseName=QA;encrypt=true;trustServerCertificate=true"
export DB_USER="sa"
export DB_PASSWORD="<sua senha>"
```

Use `config.example.properties` como modelo.

A página de teste da tela de quitação vem junto do projeto. Em `config-test.properties`,
`base.url=classpath:quitacao.html` aponta para ela, então o teste web roda em qualquer máquina.

## 3. Instalar o navegador do Playwright (primeira vez)

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"
```

## 4. Executar

```bash
# Testes de unidade e de regras de negócio (não precisam de banco nem de rede)
mvn test -Dtest=ConfigReaderTest,SimularQuitacaoBuilderTest,SimularQuitacaoServiceTest,BoletoQuitacaoValidatorTest

# Teste web da tela de quitação (sem janela)
mvn test -Dtest=QuitacaoWebTest -Dheadless=true

# Suíte completa
mvn test
```

## 5. SQL Server local (opcional)

```bash
export MSSQL_SA_PASSWORD="<senha forte>"
docker compose up -d
```

## 6. API financeira local (opcional)

O módulo `local-financial-api` sobe uma API Spring Boot na porta 8081, usada pelos testes de integração REST.

```bash
cd local-financial-api
mvn spring-boot:run
```

## 7. Relatório Allure

```bash
allure serve target/allure-results
```
