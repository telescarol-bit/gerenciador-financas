package com.carolina.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class TransacaoTest {

    private static final String DESCRICAO_PADRAO_DESPESA = "Lanche da tarde";
    private static final String DESCRICAO_PADRAO_RECEITA = "Salário";
    private static final LocalDate DATA_PADRAO = LocalDate.of(2026, 12, 23);

    // =========================
    // VALIDAÇÃO DA CRIAÇÃO
    // =========================

    @Test
    void deveCriarTransacaoValida() {
        Transacao transacao = new Transacao(new BigDecimal("100"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);

        assertEquals(new BigDecimal("100.00"), transacao.getValor());
        assertEquals(DATA_PADRAO, transacao.getData());
        assertEquals(Categoria.ALIMENTACAO, transacao.getCategoria());
        assertEquals(DESCRICAO_PADRAO_DESPESA, transacao.getDescricao());
    }

    // =========================
    // VALIDAÇÃO DO VALOR
    // =========================

    @Test
    void deveLancarExcecaoQuandoValorForZero() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("0"), DATA_PADRAO, Categoria.ALIMENTACAO,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("O campo valor de transação deve ser maior que zero.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoValorForNegativo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("-0.01"), DATA_PADRAO, Categoria.ALIMENTACAO,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("O campo valor de transação deve ser maior que zero.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoDeValorNegativoParaNegativoComMaisDeDuasCasasDecimais() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("-0.001"), DATA_PADRAO, Categoria.ALIMENTACAO,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("O campo valor de transação deve ser maior que zero.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoValorForNulo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(null, DATA_PADRAO, Categoria.ALIMENTACAO,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("O campo valor de transação não deve ser nulo.", e.getMessage());
    }

    @Test
    void deveAceitarValorComMaisDeDuasCasasDecimaisQuandoCasasExcedentesForemZero() {
        Transacao transacao = new Transacao(new BigDecimal("10.000"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        assertEquals(new BigDecimal("10.00"), transacao.getValor());
    }

    @Test
    void deveAceitarValorComZerosExcedentesNaEscala() {
        Transacao transacao = new Transacao(new BigDecimal("10.5000"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        assertEquals(new BigDecimal("10.50"), transacao.getValor());
    }

    @Test
    void deveAceitarMenorValorPossivel() {
        Transacao transacao = new Transacao(new BigDecimal("0.01"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        assertEquals(new BigDecimal("0.01"), transacao.getValor());
    }

    @Test
    void deveAceitarValorComUmaCasaDecimal() {
        Transacao transacao = new Transacao(new BigDecimal("10.5"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        assertEquals(new BigDecimal("10.50"), transacao.getValor());
    }

    @Test
    void deveLancarExcecaoQuandoMaiorQueDuasCasasDecimais() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("10.001"), DATA_PADRAO, Categoria.ALIMENTACAO,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("O campo valor de transação não pode possuir mais de duas casas decimais.", e.getMessage());
    }

    // =======================================
    // VALIDAÇÃO DO RETORNO DO VALOR COM SINAL
    // =======================================

    @Test
    void deveRetornarValorNegativoQuandoCategoriaForDespesa() {
        Transacao transacao = new Transacao(new BigDecimal("100"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        assertEquals(new BigDecimal("-100.00"), transacao.obterValorComSinal());
    }

    @Test
    void deveRetornarValorPositivoQuandoCategoriaForReceita() {
        Transacao transacao = new Transacao(new BigDecimal("100"), DATA_PADRAO, Categoria.SALARIO,
                DESCRICAO_PADRAO_RECEITA);
        assertEquals(new BigDecimal("100.00"), transacao.obterValorComSinal());
    }

    // =========================
    // VALIDAÇÃO DA CATEGORIA
    // =========================

    @Test
    void deveLancarExcecaoQuandoCategoriaForNula() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("100"), DATA_PADRAO, null,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("A categoria não deve ser nula.", e.getMessage());
    }

    // =========================
    // VALIDAÇÃO DA DESCRIÇÃO
    // =========================

    @Test
    void deveLancarExcecaoQuandoDescricaoEstiverEmBranco() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("100"), DATA_PADRAO, Categoria.ALIMENTACAO,
                    "  ");
        });
        assertEquals("A descrição não deve ser nula ou em branco.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoDescricaoForNula() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("100"), DATA_PADRAO, Categoria.ALIMENTACAO,
                    null);
        });
        assertEquals("A descrição não deve ser nula ou em branco.", e.getMessage());
    }

    // =========================
    // VALIDAÇÃO DA DATA
    // =========================

    @Test
    void deveLancarExcecaoQuandoDataForNula() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new Transacao(new BigDecimal("1000"), null, Categoria.ALIMENTACAO,
                    DESCRICAO_PADRAO_DESPESA);
        });
        assertEquals("A data não deve ser nula.", e.getMessage());
    }
}
