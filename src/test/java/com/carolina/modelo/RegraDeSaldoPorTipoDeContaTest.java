package com.carolina.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.carolina.excecoes.SaldoInsuficienteException;

public class RegraDeSaldoPorTipoDeContaTest {

    private static final String NOME = "Ana";
    private static final BigDecimal SALDO_INICIAL = new BigDecimal("100");
    private static final BigDecimal TAXA_RENDIMENTO_MENSAL = new BigDecimal("0.005"); // Representação decimal do
                                                                                      // Percentual
    private static final BigDecimal LIMITE = new BigDecimal("100");
    private static final String DESCRICAO_PADRAO_DESPESA = "Amortecedor";
    private static final LocalDate DATA_PADRAO = LocalDate.of(2026, 12, 23);
    private static final BigDecimal VALOR_TRANSACAO = new BigDecimal("150");

    // ======================
    // VALIDAÇÃO POLIMORFISMO
    // ======================

    // A mesma Despesa deve ser aceita em ContaCorrente e recusada em ContaPoupanca
    // e ContaCarteira.

    @Test
    void aDespesaDeveSerAceitaEmContaCorrente() throws SaldoInsuficienteException {
        Conta contaCorrente = new ContaCorrente(NOME, SALDO_INICIAL, LIMITE);
        Transacao transacao = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        contaCorrente.adicionarTransacao(transacao);
        assertEquals(new BigDecimal("-50.00"), contaCorrente.calcularSaldo());
    }

    @Test
    void aDespesaDeveSerRecusadaEmContaPoupanca() throws SaldoInsuficienteException {
        Conta contaPoupanca = new ContaPoupanca(NOME, SALDO_INICIAL, TAXA_RENDIMENTO_MENSAL);
        Transacao transacao = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> {
            contaPoupanca.adicionarTransacao(transacao);
        });
        assertEquals("Transação não realizada. Saldo disponível R$ 100.00. Valor transação: R$ 150.00.",
                e.getMessage());
        assertEquals(new BigDecimal("100.00"), contaPoupanca.calcularSaldo());
        assertTrue(contaPoupanca.consultarTransacoes().isEmpty());
    }

    @Test
    void aDespesaDeveSerRecusadaEmContaCarteira() throws SaldoInsuficienteException {
        Conta contaCarteira = new ContaCarteira(NOME, SALDO_INICIAL);
        Transacao transacao = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> {
            contaCarteira.adicionarTransacao(transacao);
        });
        assertEquals("Transação não realizada. Saldo disponível R$ 100.00. Valor transação: R$ 150.00.",
                e.getMessage());
        assertEquals(new BigDecimal("100.00"), contaCarteira.calcularSaldo());
        assertTrue(contaCarteira.consultarTransacoes().isEmpty());
    }
}
