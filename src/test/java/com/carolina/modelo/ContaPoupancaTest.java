package com.carolina.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.carolina.excecoes.SaldoInsuficienteException;

public class ContaPoupancaTest {
    private static final String NOME = "Ana";
    private static final BigDecimal SALDO_INICIAL = new BigDecimal("100");
    private static final BigDecimal TAXA_RENDIMENTO_MENSAL = new BigDecimal("0.005"); // Representação decimal do
                                                                                      // Percentual
    private static final String DESCRICAO_PADRAO_DESPESA = "Lanche da tarde";
    private static final String DESCRICAO_PADRAO_RECEITA = "Salário";
    private static final LocalDate DATA_PADRAO = LocalDate.of(2026, 12, 23);
    private static final BigDecimal VALOR_TRANSACAO = new BigDecimal("50");
    private ContaPoupanca contaPadrao;

    @BeforeEach
    void setUp() {
        contaPadrao = new ContaPoupanca(NOME, SALDO_INICIAL, TAXA_RENDIMENTO_MENSAL);
    }

    // =========================
    // VALIDAÇÃO DA CRIAÇÃO
    // =========================

    @Test
    void deveCriarContaPoupancaValida() {
        assertEquals(NOME, contaPadrao.getNome());
        assertEquals(new BigDecimal("100.00"), contaPadrao.getSaldoInicial());
        assertEquals(new BigDecimal("0.005"), contaPadrao.getTaxaRendimentoMensal());
    }

    // =========================
    // VALIDAÇÃO DO NOME
    // =========================

    @Test
    void deveLancarExcecaoNomeNulo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(null, SALDO_INICIAL, TAXA_RENDIMENTO_MENSAL);
        });
        assertEquals("O nome não deve ser nulo ou em branco.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoNomeEmBranco() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca("  ", SALDO_INICIAL, TAXA_RENDIMENTO_MENSAL);
        });
        assertEquals("O nome não deve ser nulo ou em branco.", e.getMessage());
    }

    // ==========================
    // VALIDAÇÃO DO SALDO INICIAL
    // ==========================

    @Test
    void deveLancarExcecaoSaldoInicialNulo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, null, TAXA_RENDIMENTO_MENSAL);
        });
        assertEquals("O saldo inicial não deve ser nulo", e.getMessage());
    }

    @Test
    void deveLancarExcecaoSaldoInicialNegativo() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, new BigDecimal("-0.01"), TAXA_RENDIMENTO_MENSAL);
        });
        assertEquals("O saldo inicial deve ser maior ou igual a zero", e.getMessage());
    }

    @Test
    void deveLancarExcecaoSaldoInicialComMaisDeDuasCasasDecimais() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, new BigDecimal("0.001"), TAXA_RENDIMENTO_MENSAL);
        });
        assertEquals("O saldo inicial não pode possuir mais de duas casas decimais.", e.getMessage());
    }

    @Test
    void deveLancarExcecaoDeNegativoParaSaldoInicialNegativoComMaisDeDuasCasasDecimais() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, new BigDecimal("-0.001"), TAXA_RENDIMENTO_MENSAL);
        });
        assertEquals("O saldo inicial deve ser maior ou igual a zero", e.getMessage());
    }

    @Test
    void deveAceitarSaldoInicialZero() {
        ContaPoupanca conta = new ContaPoupanca(NOME, new BigDecimal("0"), TAXA_RENDIMENTO_MENSAL);
        assertEquals(new BigDecimal("0.00"), conta.getSaldoInicial());
    }

    // ==================
    // VALIDAÇÃO DA TAXA
    // ==================

    @Test
    void deveLancarExcecaoTaxaNula() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, SALDO_INICIAL, null);
        });
        assertEquals("A taxa não deve ser nulo", e.getMessage());
    }

    @Test
    void deveLancarExcecaoTaxaZerada() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, SALDO_INICIAL, new BigDecimal("0"));
        });
        assertEquals("A taxa deve ser maior que zero", e.getMessage());
    }

    @Test
    void deveLancarExcecaoTaxaNegativa() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            new ContaPoupanca(NOME, SALDO_INICIAL, new BigDecimal("-0.001"));
        });
        assertEquals("A taxa deve ser maior que zero", e.getMessage());
    }

    // ========================================
    // VALIDAÇÃO SALDO APÓS RECEITAS E DESPESAS
    // ========================================

    @Test
    void saldoCorretoAposReceita() throws SaldoInsuficienteException {
        Transacao receita = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.SALARIO, DESCRICAO_PADRAO_RECEITA);
        contaPadrao.adicionarTransacao(receita);

        assertEquals(new BigDecimal("150.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void saldoCorretoAposReceitaMaiorQueSaldo() throws SaldoInsuficienteException {
        Transacao receita = new Transacao(new BigDecimal("150"), DATA_PADRAO, Categoria.SALARIO,
                DESCRICAO_PADRAO_RECEITA);
        contaPadrao.adicionarTransacao(receita);

        assertEquals(new BigDecimal("250.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void saldoCorretoAposDespesa() throws SaldoInsuficienteException {
        Transacao despesa = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        contaPadrao.adicionarTransacao(despesa);

        assertEquals(new BigDecimal("50.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void saldoCorretoAposDespesaIgualASaldo() throws SaldoInsuficienteException {
        Transacao despesa = new Transacao(new BigDecimal("100"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        contaPadrao.adicionarTransacao(despesa);

        assertEquals(new BigDecimal("0.00"), contaPadrao.calcularSaldo());
    }

    @Test
    void deveLancarExcecaoSaldoInsuficiente() {
        Transacao despesa = new Transacao(new BigDecimal("100.01"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);

        SaldoInsuficienteException e = assertThrows(SaldoInsuficienteException.class, () -> {
            contaPadrao.adicionarTransacao(despesa);
        });
        assertEquals("Transação não realizada. Saldo disponível R$ 100.00. Valor transação: R$ 100.01", e.getMessage());
        assertEquals(new BigDecimal("100.00"), contaPadrao.calcularSaldo());
        assertTrue(contaPadrao.consultarTransacoes().isEmpty());
    }

    // =======================
    // VALIDAÇÃO DE TRANSAÇÕES
    // =======================

    @Test
    void deveLancarExcecaoTransacaoNula() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            contaPadrao.adicionarTransacao(null);
        });
        assertEquals("A transação não pode ser nula", e.getMessage());
    }

    @Test
    void deveRetornarTransacoesOrdenadasPorData() throws SaldoInsuficienteException {
        ContaPoupanca conta = new ContaPoupanca(NOME, new BigDecimal("1000"), TAXA_RENDIMENTO_MENSAL);
        Transacao transacaoUm = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        Transacao transacaoDois = new Transacao(VALOR_TRANSACAO, LocalDate.of(2026, 11, 25), Categoria.SALARIO,
                DESCRICAO_PADRAO_RECEITA);
        Transacao transacaoTres = new Transacao(VALOR_TRANSACAO, LocalDate.of(2026, 6, 2), Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        conta.adicionarTransacao(transacaoUm);
        conta.adicionarTransacao(transacaoDois);
        conta.adicionarTransacao(transacaoTres);

        List<Transacao> transacoesOrdenadas = conta.consultarTransacoes();
        assertSame(transacaoTres, transacoesOrdenadas.get(0));
        assertSame(transacaoDois, transacoesOrdenadas.get(1));
        assertSame(transacaoUm, transacoesOrdenadas.get(2));
    }

    @Test
    void deveRetornarTransacoesComMesmaDataOrdenadasPorOrdemDeLancamento() throws SaldoInsuficienteException {
        ContaPoupanca conta = new ContaPoupanca(NOME, new BigDecimal("1000"), TAXA_RENDIMENTO_MENSAL);
        Transacao transacaoUm = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        Transacao transacaoDois = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.SALARIO,
                DESCRICAO_PADRAO_RECEITA);
        Transacao transacaoTres = new Transacao(VALOR_TRANSACAO, LocalDate.of(2026, 6, 2), Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);

        conta.adicionarTransacao(transacaoUm);
        conta.adicionarTransacao(transacaoDois);
        conta.adicionarTransacao(transacaoTres);

        List<Transacao> transacoes = conta.consultarTransacoes();
        assertSame(transacaoTres, transacoes.get(0));
        assertSame(transacaoUm, transacoes.get(1));
        assertSame(transacaoDois, transacoes.get(2));
    }

    @Test
    void naoDeveAceitarAlteracoesNaListaConsultaTransacao() throws SaldoInsuficienteException {
        Transacao transacaoUm = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        Transacao transacaoDois = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.SALARIO,
                DESCRICAO_PADRAO_RECEITA);
        contaPadrao.adicionarTransacao(transacaoUm);
        contaPadrao.adicionarTransacao(transacaoDois);

        List<Transacao> transacoesOrdenadas = contaPadrao.consultarTransacoes();
        assertThrows(UnsupportedOperationException.class, () -> {
            transacoesOrdenadas.clear();
        });
    }

    // ==================================
    // VALIDAÇÃO ESTIMATIVA DE RENDIMENTO
    // ==================================

    @Test
    void estimarRendimentoCorreto() throws SaldoInsuficienteException {
        ContaPoupanca conta1 = new ContaPoupanca(NOME, new BigDecimal("1000"), TAXA_RENDIMENTO_MENSAL);
        assertEquals(new BigDecimal("5.00"), conta1.estimarRendimento());
        ContaPoupanca conta2 = new ContaPoupanca(NOME, new BigDecimal("333.33"), TAXA_RENDIMENTO_MENSAL);
        assertEquals(new BigDecimal("1.67"), conta2.estimarRendimento());
        ContaPoupanca conta3 = new ContaPoupanca(NOME, new BigDecimal("1.00"), TAXA_RENDIMENTO_MENSAL);
        assertEquals(new BigDecimal("0.01"), conta3.estimarRendimento());
        ContaPoupanca conta4 = new ContaPoupanca(NOME, new BigDecimal("0.99"), TAXA_RENDIMENTO_MENSAL);
        assertEquals(new BigDecimal("0.00"), conta4.estimarRendimento());
        ContaPoupanca conta5 = new ContaPoupanca(NOME, new BigDecimal("1000"), TAXA_RENDIMENTO_MENSAL);
        conta5.adicionarTransacao(
                new Transacao(new BigDecimal("500"), DATA_PADRAO, Categoria.ALIMENTACAO, DESCRICAO_PADRAO_DESPESA));
        assertEquals(new BigDecimal("2.50"), conta5.estimarRendimento());
    }

    @Test
    void manterSaldoETransacoesSemAlteracoesAposEstimarRendimento() throws SaldoInsuficienteException {
        Transacao transacaoUm = new Transacao(new BigDecimal("10"), DATA_PADRAO, Categoria.ALIMENTACAO,
                DESCRICAO_PADRAO_DESPESA);
        Transacao transacaoDois = new Transacao(VALOR_TRANSACAO, DATA_PADRAO, Categoria.SALARIO,
                DESCRICAO_PADRAO_RECEITA);

        contaPadrao.adicionarTransacao(transacaoUm);
        contaPadrao.adicionarTransacao(transacaoDois);
        BigDecimal saldoAtual = contaPadrao.calcularSaldo();
        contaPadrao.estimarRendimento();

        List<Transacao> transacoes = contaPadrao.consultarTransacoes();

        assertEquals(saldoAtual, contaPadrao.calcularSaldo());
        assertEquals(2, transacoes.size());
    }

    @Test
    void deveEstimarRendimentoZeroParaSaldoZero(){
        ContaPoupanca conta = new ContaPoupanca(NOME, new BigDecimal("0"), TAXA_RENDIMENTO_MENSAL);
        assertEquals(new BigDecimal("0.00"), conta.estimarRendimento());
    }
}
