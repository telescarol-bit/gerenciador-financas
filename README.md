# Gerenciador de Finanças

Aplicação em Java para o registro e o controle de finanças pessoais por meio do cadastro de transações.

O projeto foi pensado com dois objetivos: gerenciar finanças pessoais de maneira prática e, ao mesmo tempo, desenvolver o aprendizado técnico em programação.

**Status:** em desenvolvimento (versão 1).

## Funcionalidades

- Contas dos tipos corrente, poupança e carteira
- Cadastro de transações (receitas e despesas) por categoria
- Cálculo do saldo e do saldo disponível
- Extrato ordenado por data
- Estimativa de rendimento da poupança
- Recusa de transações que ultrapassem o saldo disponível

## Tecnologias

- Java 17
- Maven
- Git e GitHub
- JUnit 5

## Estrutura do projeto

### Pacote `modelo`

Responsabilidade: classes e interface de domínio da aplicação.

- `Categoria`: enum das categorias de transação, cada uma associada a um tipo
- `TipoTransacao`: enum com os tipos receita e despesa
- `Transacao`: movimentação financeira imutável (valor, data, categoria e descrição)
- `Conta`: classe abstrata com saldo inicial, transações e saldo disponível
- `ContaCorrente`: possui limite, que permite saldo negativo até esse valor
- `ContaPoupanca`: possui taxa mensal e estimativa de rendimento
- `ContaCarteira`: representa dinheiro físico
- `Rentavel`: interface das contas que estimam rendimento

### Pacote `excecoes`

Responsabilidade: exceções de domínio, lançadas quando uma regra de negócio recusa uma operação.

- `SaldoInsuficienteException`

### Pacote `util`

Responsabilidade: validação de dados numéricos e normalização de escala em `BigDecimal`.

- `ValidacaoNormalizacaoValor`

## Decisões técnicas

- **Saldo calculado a partir das transações, e não guardado:** evita que o saldo e a lista de transações divirjam. Calculado, o saldo tem uma única fonte da verdade.
- **`BigDecimal` com duas casas, criado a partir de texto:** o tipo `double` não representa exatamente alguns números decimais (como 0,1), porque usa representação binária de ponto flutuante. Com `BigDecimal`, os cálculos monetários ficam precisos. Valores com mais de duas casas decimais são recusados, nunca arredondados em silêncio.
- **Transação imutável (sem setters):** o histórico não muda sozinho, o objeto pode ser compartilhado com segurança e uma edição exigiria o registro das alterações. Para corrigir um lançamento, a ideia é removê-lo e lançá-lo novamente (a remoção ainda será implementada).
- **Tipo da transação definido pela categoria:** cada categoria informa se é receita ou despesa, o que impede registrar, por exemplo, um salário como despesa. A limitação é que uma categoria só pode ter um tipo.
- **Data sem hora e regra de ordenação:** para análises por mês, por categoria ou por conta, o dia basta, como no extrato de um banco. A hora só seria necessária para análises por horário do dia, para ordenar sem ambiguidade compras do mesmo dia ou para conciliar com o extrato do banco ao minuto. Transações na mesma data mantêm a ordem de cadastro. Trocar `LocalDate` por `LocalDateTime` no futuro é possível, pois a decisão está isolada em `Transacao`.
- **Rendimento registrado manualmente e apenas estimado pelo sistema:** o valor creditado pelo banco depende de regras dele (datas de aniversário, índices), então recalculá-lo no aplicativo divergiria do extrato real. O sistema registra o crédito real como receita (categoria `RENDIMENTO`) e estima o próximo mês com a taxa mensal.
- **Categorias fixas em enum:** padronizam as categorias e facilitam a extração de informações sobre gastos. A limitação é que o usuário não cria categorias, e alterar a lista exige alterar o código.
- **Exceção verificada para saldo insuficiente:** dados inválidos lançam `IllegalArgumentException`, mas a recusa por saldo é uma regra de negócio provocada por uma entrada válida. Por isso existe uma exceção própria e verificada, que obriga quem chama a tratá-la.
- **Hierarquia de contas:** `Conta` é uma classe abstrata. O saldo disponível, por padrão igual ao saldo, é sobrescrito pela conta corrente (saldo mais limite), e a regra de recusa fica em um só lugar.
- **Interface `Rentavel`:** representa o rendimento como uma capacidade, e não como parte de toda conta. Apenas `ContaPoupanca` a implementa, mas outras classes poderão implementá-la no futuro.

## Como executar os testes

O projeto possui testes automatizados para o modelo e para as validações.

Requisitos: JDK 17 ou superior e Maven.

```
mvn test
```

## Objetivo de aprendizado

Desenvolver a aplicação por completo, compreendendo cada etapa do desenvolvimento em programação.

## Melhorias futuras

- Remoção de transações (exige identificador)
- Persistência em banco de dados
- API
- Frontend
- Categorias criadas pelo usuário
- Simulador de rendimento