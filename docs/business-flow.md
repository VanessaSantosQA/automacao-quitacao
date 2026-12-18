# Fluxo de negócio: quitação e pagamentos

O projeto valida o ciclo de pagamento de um contrato financeiro: consultar a conta, simular a quitação, gerar o boleto e conferir o resultado no banco.

## Etapas validadas

1. **Consulta da conta**: dados do contrato (valor mínimo, valor total).
2. **Simulação de quitação**: pela tela e pelo serviço SOAP `SimularQuitacao`.
3. **Geração de boleto**: valor, vencimento e linha digitável.
4. **Pagamento**: aplicado conforme o cenário escolhido.
5. **Conferência no banco**: comparação dos dados antes e depois da operação.

## Cenários de pagamento (`PaymentScenario`)

| Cenário | Valor pago | Resultado esperado |
|---|---|---|
| `BELOW_MINIMUM` | 50% do valor mínimo | Pagamento abaixo do mínimo, tratado como insuficiente |
| `MINIMUM` | Valor mínimo | Pagamento mínimo aceito |
| `PARTIAL_20` | Mínimo + 20% da diferença até o total | Pagamento parcial |
| `PARTIAL_60` | Mínimo + 60% da diferença até o total | Pagamento parcial |
| `TOTAL` | Valor total | Quitação integral |
| `ABOVE_TOTAL` | Total + 10% | Pagamento acima do devido |

Fórmula do parcial: `valor = mínimo + (total − mínimo) × percentual`, com 2 casas decimais e arredondamento HALF_UP.

## Regras validadas pelo `PaymentAmountCalculator`

- Valores devem ser maiores que zero.
- O valor total deve ser maior que o valor mínimo.
- O percentual do parcial deve estar entre 0 e 1 (exclusivo).
