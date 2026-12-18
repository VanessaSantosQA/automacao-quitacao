
<div align="center">

# 🧪 QA Automation | Financial Testing

### Automação de Testes e Validação de Sistemas Financeiros

**Java • Playwright • JUnit 5 • API Testing • SQL Server**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Playwright](https://img.shields.io/badge/Playwright-Automation-2EAD33?style=for-the-badge&logo=playwright&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![SQL Server](https://img.shields.io/badge/SQL_Server-Database-CC2927?style=for-the-badge&logo=microsoftsqlserver&logoColor=white)

**Desenvolvido por Vanessa Santos | Quality Assurance**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Vanessa_Santos-0A66C2?style=flat-square&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/vanessasantos-qa/)
[![GitHub](https://img.shields.io/badge/GitHub-VanessaSantosQA-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/VanessaSantosQA)

</div>

---

## 📌 Sobre o projeto

Projeto de **Quality Assurance e Automação de Testes** desenvolvido para validar operações financeiras, com foco em qualidade de software, confiabilidade dos dados e regras de negócio.

A solução contempla testes de interface Web, integração com serviços SOAP/HTTP e validações em banco de dados SQL Server.

> 🎯 **Objetivo:** garantir que as operações financeiras sejam processadas corretamente, validando os resultados na aplicação, nos serviços e no banco de dados.

---

## 🚀 O que desenvolvi

| Área | Implementação |
|---|---|
| 🌐 Testes Web | Automação de funcionalidades com Java e Playwright |
| 🧪 Testes funcionais | Validação de cenários e regras de negócio |
| 🔗 Testes de API | Integração e validação de serviços SOAP/HTTP |
| 🗄️ Banco de dados | Consultas e validações SQL Server com JDBC |
| 💰 Regras financeiras | Pagamentos, cálculos, quitação e boletos |
| 🏗️ Arquitetura | Page Object Model e organização em camadas |
| 📋 Qualidade | Verificações, resultados e evidências de testes |

---

## 🛠️ Stack tecnológica

### Automação e desenvolvimento

- **Linguagem:** Java 21
- **Automação Web:** Playwright
- **Framework de testes:** JUnit 5
- **Gerenciamento de dependências:** Maven
- **Padrão de projeto:** Page Object Model

### APIs e dados

- **Integração:** SOAP/HTTP
- **Banco de dados:** SQL Server
- **Conectividade:** JDBC
- **Versionamento:** Git e GitHub

### Estratégias de testes

`Testes Funcionais` `Regressão` `Integração` `E2E` `Validação de Regras de Negócio`

---

## 🔄 Fluxo de validação financeira

```mermaid
flowchart TD
    A["Preparar massa de teste"] --> B["Consultar estado inicial no banco"]
    B --> C["Executar operação financeira"]
    C --> D["Validar resposta da aplicação/API"]
    D --> E["Consultar registros no SQL Server"]
    E --> F{"Resultados corretos?"}
    F -->|Sim| G["Registrar sucesso e evidências"]
    F -->|Não| H["Investigar falha e registrar defeito"]
```

Esse fluxo representa a abordagem de validação de ponta a ponta utilizada no projeto, desde a preparação dos dados até a análise dos resultados financeiros.

---

## 💰 Cenários financeiros

O projeto aborda validações relacionadas a:

- Pagamento mínimo, parcial e integral.
- Simulação de quitação.
- Geração e validação de boletos.
- Consultas de informações financeiras no banco.
- Comparação de dados antes e depois das operações.
- Validação de regras e cálculos financeiros.

---

## 📂 Estrutura e documentação

| Recurso | Descrição |
|---|---|
| [Código-fonte](./src) | Implementação dos componentes e testes |
| [Workflows](./.github/workflows) | Configurações de automação no GitHub |
| [Como executar](./docs/getting-started.md) | Pré-requisitos, configuração e comandos |
| [Arquitetura](./docs/architecture.md) | Camadas, padrões e fluxo de um teste |
| [Fluxo de negócio](./docs/business-flow.md) | Etapas e cenários de pagamento validados |
| [Modelo de domínio](./docs/domain-model.md) | Classes principais e como se relacionam |
| [Base de conhecimento](./docs/knowledge.md) | Termos do negócio e técnicas de teste |
| [Roadmap](./docs/roadmap.md) | O que está pronto e próximos passos |

---

## 👩‍💻 Sobre a desenvolvedora

**Vanessa Santos | Quality Assurance**

Estudante de **Análise e Desenvolvimento de Sistemas**, com previsão de conclusão em 2028.

Experiência prática em testes manuais, automação Web, testes de API e validação de dados com SQL.

Interesse em Quality Engineering, boas práticas de testes, automação e melhoria contínua.

🎯 **Objetivo profissional:** QA Júnior ou Estágio em Quality Assurance.

<div align="center">

### 🤝 Vamos nos conectar?

[LinkedIn](https://www.linkedin.com/in/vanessasantos-qa/) • [GitHub](https://github.com/VanessaSantosQA)

**Quality is built, tested and continuously improved.**

</div>

---

## ⚡ Execução rápida

```bash
# Testes de unidade e regras de negócio
mvn test -Dtest=ConfigReaderTest,SimularQuitacaoBuilderTest,SimularQuitacaoServiceTest,BoletoQuitacaoValidatorTest

# Teste web da tela de quitação, sem janela
mvn test -Dtest=QuitacaoWebTest -Dheadless=true
```

Passo a passo completo em [docs/getting-started.md](./docs/getting-started.md).
