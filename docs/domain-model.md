# Modelo de domínio

| Classe | Tipo | O que representa |
|---|---|---|
| `ContratoData` | model | Dados de um contrato usados como massa de teste |
| `InvoicePaymentData` | record | Fatura com valor mínimo e valor total |
| `PaymentContext` | classe | Contexto de um pagamento: mínimo, total e valor a pagar |
| `PaymentInstruction` | record | Cenário de pagamento + valor calculado |
| `PaymentScenario` | enum | Os 6 cenários de pagamento (ver `business-flow.md`) |
| `BoletoQuitacao` | record | Boleto gerado na quitação (valor, vencimento, linha digitável) |
| `BoletoQuitacaoRecord` / `PaymentRecord` | record | Linhas lidas do banco para comparação |
| `SimularQuitacaoRequest` / `SimularQuitacaoResponse` | classe | Envelope SOAP de simulação e sua resposta |

## Relação entre as classes

```text
InvoicePaymentData + PaymentScenario
        │
        ▼  PaymentScenarioResolver
PaymentContext (mínimo, total, valor a pagar)
        │
        ▼  Flow / Service
BoletoQuitacao  ──►  BoletoQuitacaoValidator  ◄──  BoletoQuitacaoRecord (banco)
```
