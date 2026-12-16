# SmartBudget AI

API financeira com Java 21, Spring Boot 4.2.0, Spring AI 2.1.0, ChatClient, Tool Calling, JPA, H2 e suporte a MySQL.

## Requisitos
- JDK 21 e Maven 3.9+
- Chave OpenAI para utilizar o endpoint de IA (cobranca conforme sua conta)

## Executar
```bash
export OPENAI_API_KEY="sua-chave"
mvn spring-boot:run
```
No Windows PowerShell: `$env:OPENAI_API_KEY="sua-chave"`.
Sem chave real, endpoints REST de transacoes funcionam, mas o chat nao.
Por padrao usa H2 em memoria: dados desaparecem ao reiniciar.

## MySQL opcional
Crie o banco: `CREATE DATABASE smartbudget;` e configure `DB_URL=jdbc:mysql://localhost:3306/smartbudget`, `DB_USER` e `DB_PASSWORD` antes de iniciar. Nao coloque senhas no Git.

## Exemplos
```bash
curl -X POST http://localhost:8080/api/transactions -H 'Content-Type: application/json' -d '{"type":"EXPENSE","amount":85.00,"category":"Alimentacao","description":"Almoco"}'
curl http://localhost:8080/api/transactions
curl http://localhost:8080/api/transactions/balance
curl 'http://localhost:8080/api/transactions/expenses?category=Alimentacao&year=2026&month=12'
curl 'http://localhost:8080/api/transactions/summary?year=2026&month=12'
curl -X POST http://localhost:8080/api/assistant/chat -H 'Content-Type: application/json' -d '{"message":"Qual e meu saldo?"}'
```

## Testes
`mvn test`

## Evolucao implementada
Consulta de despesas por categoria e resumo mensal, com validacao de valor positivo e testes unitarios. O assistente usa ferramentas Java para executar operacoes reais no banco.

## Arquitetura
Controller -> Service -> Repository -> JPA; ChatClient -> FinancialTools -> TransactionService.

## Limites importantes
Esta versao inclui **texto e Tool Calling**, mas **nao inclui transcricao de audio nem sintese de voz**. Esses recursos exigem integracao adicional com modelos de audio. Nao ha autenticacao nem isolamento por usuario: projeto demonstrativo, nao indicado para dados financeiros reais ou exposicao publica. Operacoes por IA podem custar dinheiro e devem ser revisadas. `ddl-auto=update` e apenas para desenvolvimento.

## Aprendizados a validar
Entender a separacao entre a interpretacao feita pela IA e as regras e persistencia executadas pela aplicacao. Execute os testes e personalize este texto antes de entregar na DIO.

Referencia: https://github.com/digitalinnovationone/dio-spring-boot-learning-track/blob/main/05-spring-ai/README.md
