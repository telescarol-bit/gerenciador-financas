package com.carolina.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.carolina.excecoes.SaldoInsuficienteException;

public class ContaCorrenteTest {
    private static final String NOME = "Ana";
    private static final BigDecimal SALDO_INICIAL = new BigDecimal("100");
    private static final BigDecimal LIMITE = new BigDecimal("100");
    private static final BigDecimal VALOR_TRANSACAO = new BigDecimal("100");
    private static final LocalDate DATA_PADRAO = LocalDate.of(2026, 12, 29);
    private static final String DESCRICAO_PADRAO_DESPESA = "Amortecedor";
    private static final String DESCRICAO_PADRAO_RECEITA = "Pensão Alimentícia";

    private ContaCorrente contaPadrao;

    @BeforeEach
    void setUp() {
        contaPadrao = new ContaCorrente(NOME, SALDO_INICIAL, LIMITE);
    }

    // =========================
    // VALIDAÇÃO DA CRIAÇÃO
    // =========================

    @Test
    void criarContaCorrenteValida() {
        assertEquals(NOME, contaPadrao.getNome());
        assertEquals(new BigDecimal("100.00"), contaPadrao.getSaldoInicial());
        assertEquals(new BigDecimal("100.00"), contaPadrao.getLimite());
    }

    // ================
    // VALIDAÇÃO LIMITE
    // ================

    @Test
    void deveLancarExcecaoLimiteNulo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaCorrente(NOME, SALDO_INICIAL, null);
        });
        assertEquals("O campo limite não deve ser nulo.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoLimiteNegativo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaCorrente(NOME, SALDO_INICIAL, new BigDecimal("-0.01"));
        });
        assertEquals("O campo limite deve ser maior ou igual a zero.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoLimiteComMaisDeDuasCasasDecimais() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaCorrente(NOME, SALDO_INICIAL, new BigDecimal("0.001"));
        });
        assertEquals("O campo limite não pode possuir mais de duas casas decimais.", e.getMessage());
    }

    @Test
    void deveAceitarLimiteZero() {
        ContaCorrente conta = new ContaCorrente(NOME, SALDO_INICIAL, new BigDecimal("0"));
        assertEquals(new BigDecimal("0.00"), conta.getLimite());
    }

    // ========================================
    // VALIDAÇÃO SALDO APÓS RECEITAS E DESPESAS
    // ========================================

    @Test
    void deveAceitarDespesaNoMesmoValorDisponivel() throws SaldoInsuficienteException {
        Transacao transacao = new Transacao(new BigDecimal("200"), DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        contaPadrao.adicionarTransacao(transacao);
        assertEquals(new BigDecimal("-100.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void deveLancarExcecaoSaldoIndisponivel() {
        Transacao transacao = new Transacao(new BigDecimal("200.01"), DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> {
            contaPadrao.adicionarTransacao(transacao);
        });
        assertEquals("Transação não realizada. Saldo disponível R$ 200.00. Valor transação: R$ 200.01.",
                e.getMessage());
        assertEquals(new BigDecimal("200.00"), contaPadrao.calcularSaldoDisponivel());
        assertTrue(contaPadrao.consultarTransacoes().isEmpty());
    }

    @Test
    void deveAceitarDespesaMaiorQueSaldoMasDentroDoLimite() throws SaldoInsuficienteException {
        Transacao transacao = new Transacao(new BigDecimal("150"), DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        contaPadrao.adicionarTransacao(transacao);
        assertEquals(new BigDecimal("-50.00"), contaPadrao.calcularSaldo());
        Transacao transacaoDois = new Transacao(new BigDecimal("50"), DATA_PADRAO, Categoria.CARRO, "Disco de freio");
        contaPadrao.adicionarTransacao(transacaoDois);
        assertEquals(new BigDecimal("-100.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void deveRecusarDespesaAcimaDoLimiteComSaldoNegativo() throws SaldoInsuficienteException {
        Transacao transacao = new Transacao(new BigDecimal("150"), DATA_PADRAO, Categoria.CARRO, "Rodas");
        contaPadrao.adicionarTransacao(transacao);
        Transacao transacaoDois = new Transacao(new BigDecimal("60"), DATA_PADRAO, Categoria.ALIMENTACAO, "Almoço");
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> {
            contaPadrao.adicionarTransacao(transacaoDois);
        });
        assertEquals("Transação não realizada. Saldo disponível R$ 50.00. Valor transação: R$ 60.00.", e.getMessage());
        assertEquals(new BigDecimal("-50.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void deveAceitarReceitaComSaldoNegativo() throws SaldoInsuficienteException {
        Transacao transacao = new Transacao(new BigDecimal("150"), DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        contaPadrao.adicionarTransacao(transacao);
        Transacao transacaoDois = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.PENSAO_RECEBIDA,
                DESCRICAO_PADRAO_RECEITA);
        contaPadrao.adicionarTransacao(transacaoDois);
        assertEquals(new BigDecimal("50.00"), contaPadrao.calcularSaldo());
    }

}