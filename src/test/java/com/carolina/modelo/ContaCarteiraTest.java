package com.carolina.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.carolina.excecoes.SaldoInsuficienteException;

public class ContaCarteiraTest {
    private static final String NOME = "Ana";
    private static final BigDecimal SALDO_INICIAL = new BigDecimal("100");
    private static final LocalDate DATA_PADRAO = LocalDate.of(2026, 12, 29);
    private static final String DESCRICAO_PADRAO_DESPESA = "Amortecedor";
    private static final String DESCRICAO_PADRAO_RECEITA = "Pensão Alimentícia";
    private ContaCarteira contaPadrao;

    @BeforeEach
    void setUp() {
        contaPadrao = new ContaCarteira(NOME, SALDO_INICIAL);
    }

    // =========================
    // VALIDAÇÃO DA CRIAÇÃO
    // =========================

    @Test
    void deveCriarContaCarteiraValida() {
        assertEquals(NOME, contaPadrao.getNome());
        assertEquals(new BigDecimal("100.00"), contaPadrao.getSaldoInicial());
    }

    // ========================================
    // VALIDAÇÃO SALDO APÓS RECEITAS E DESPESAS
    // ========================================

    @Test
    void deveRecusarDespesaAcimaDoSaldo() {
        Transacao transacao = new Transacao(new BigDecimal("100.01"), DATA_PADRAO, Categoria.CARRO,
                DESCRICAO_PADRAO_DESPESA);
        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> {
            contaPadrao.adicionarTransacao(transacao);
        });
        assertEquals("Transação não realizada. Saldo disponível R$ 100.00. Valor transação: R$ 100.01.",
                e.getMessage());
        assertEquals(new BigDecimal("100.00"), contaPadrao.calcularSaldo());
        assertTrue(contaPadrao.consultarTransacoes().isEmpty());
    }

    @Test
    void deveAceitarReceitaAcimaDoSaldo() throws SaldoInsuficienteException {
        Transacao transacao = new Transacao(new BigDecimal("150"), DATA_PADRAO, Categoria.PENSAO_RECEBIDA,
                DESCRICAO_PADRAO_RECEITA);
        contaPadrao.adicionarTransacao(transacao);
        assertEquals(new BigDecimal("250.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void deveAceitarReceitaComSaldoZerado() throws SaldoInsuficienteException {
        ContaCarteira conta = new ContaCarteira(NOME, new BigDecimal("0"));
        Transacao transacao = new Transacao(new BigDecimal("150"), DATA_PADRAO, Categoria.PENSAO_RECEBIDA,
                DESCRICAO_PADRAO_RECEITA);
        conta.adicionarTransacao(transacao);
        assertEquals(new BigDecimal("150.00"), conta.calcularSaldo());
    }
}
