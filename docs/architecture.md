# Arquitetura

O framework separa **o que é testado** (regras e fluxos) de **como se acessa** cada camada (tela, serviço, banco). Assim um mesmo cenário financeiro pode ser validado pela interface, pela API e pelo banco.

## Camadas

| Pacote | Responsabilidade |
|---|---|
| `config` | Leitura de configurações por ambiente (`ConfigReader`, `EnvironmentConfig`, `BrowserConfig`, `DatabaseConfig`, `SoapConfig`) |
| `factory` | Criação do Playwright, navegador e contexto (`PlaywrightFactory`, `BrowserFactory`, `BrowserContextFactory`) |
| `pages` / `locators` | Page Object Model: ações da tela (`QuitacaoPage`) separadas dos seletores (`QuitacaoLocators`) |
| `flow` | Fluxos de negócio que combinam tela e serviços (`QuitacaoFlow`, `PaymentScenarioFlow`) |
| `business` | Regras financeiras: cenários de pagamento e cálculo de valores |
| `integrations/rest` | Cliente REST (Rest Assured) com especificações de request e response |
| `integrations/soap` | Cliente SOAP: builder do XML, envio, parser da resposta e service |
| `database` / `repository` | Acesso ao SQL Server via JDBC e consultas por domínio |
| `validator` | Validações de resultado (ex.: boleto de quitação) |
| `testdata` / `excel` | Massa de dados: Faker, planilhas `.xlsx` e `.csv` |
| `utils` | Esperas e capturas de tela |

## Fluxo de um teste

```text
Teste (JUnit 5)
   └── Flow  ──► Page Object ──► Playwright ──► Tela
          ├────► Service SOAP/REST ──► API
          └────► Repository ──► SQL Server
   └── Validator / AssertJ ──► resultado esperado
   └── BaseTest ──► evidência (screenshot) + Allure
```

## Decisões

- **Configuração externa:** nada de senha ou caminho fixo no código; tudo por arquivo, variável de ambiente ou `-D`.
- **Page Object + Locators:** mudança de tela altera só um lugar.
- **BigDecimal com 2 casas e arredondamento HALF_UP** em todos os cálculos financeiros.
- **Evidências automáticas:** o `BaseTest` captura a tela ao fim de cada teste web.
- **CI no GitHub Actions:** testes de unidade, teste web sem janela e testes de API a cada push e pull request.
