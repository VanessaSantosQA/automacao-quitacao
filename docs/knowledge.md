# Base de conhecimento

## Termos do negócio

- **Quitação:** pagamento que encerra a dívida de um contrato.
- **Quitação antecipada:** quitação antes do fim do prazo, normalmente com desconto de juros.
- **Valor mínimo:** menor valor aceito para o pagamento de uma fatura.
- **Boleto:** documento de pagamento; a **linha digitável** identifica valor, banco e vencimento.

## Técnicas de teste aplicadas

- **Teste funcional e de regressão** da tela de quitação.
- **Análise de valor limite:** abaixo do mínimo, no mínimo, parcial, total e acima do total.
- **Teste de integração:** SOAP/REST e banco de dados no mesmo cenário.
- **Validação de dados:** comparação do estado do banco antes e depois.
- **Massa de dados:** geração com Faker e leitura de planilhas.

## Padrões usados no código

- **Page Object Model** e **Locators** separados.
- **Builder** para montar o XML SOAP (`SimularQuitacaoBuilder`).
- **Factory** para navegador, contexto e massa de dados.
- **Repository** para consultas ao banco.

## Dicas de manutenção

- Seletor mudou na tela → alterar só `QuitacaoLocators`.
- Nova regra de cálculo → `PaymentAmountCalculator` + teste unitário.
- Novo ambiente → criar `config-<ambiente>.properties` e rodar com `-Denv=<ambiente>`.
