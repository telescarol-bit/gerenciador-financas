package com.carolina.modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.carolina.util.ValidacaoNormalizacaoValor;

public abstract class Conta {
    private static final String NOME_DO_CAMPO = "O saldo inicial";
    private final String nome;
    private final BigDecimal saldoInicial;
    private final List<Transacao> transacoes = new ArrayList<>();

    protected Conta(String nome, BigDecimal saldoInicial) {
        this.nome = validarNome(nome);
        this.saldoInicial = validarENormalizarSaldoInicial(saldoInicial);

    }

    private String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não deve ser nulo ou em branco.");
        }
        return nome;
    }

    private BigDecimal validarENormalizarSaldoInicial(BigDecimal saldoInicial) {
        BigDecimal valorVerificado = ValidacaoNormalizacaoValor.validarNaoNegativoENormalizarValor(saldoInicial,
                NOME_DO_CAMPO);
        return valorVerificado;
    }

    protected boolean saldoPermitido(BigDecimal saldoTotal) {
        return saldoTotal.compareTo(BigDecimal.ZERO) >= 0;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void adicionarTransacao(Transacao transacao) {
        if (transacao == null) {
            throw new IllegalArgumentException("A transação não pode ser nula");
        }
        BigDecimal saldoVerificado = calcularSaldo().add(transacao.obterValorComSinal());
        if (!saldoPermitido(saldoVerificado)) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar a transação.");
        }
        transacoes.add(transacao);
    }

    public BigDecimal calcularSaldo() {
        BigDecimal saldoTotal = saldoInicial;
        for (Transacao transacao : transacoes) {
            saldoTotal = saldoTotal.add(transacao.obterValorComSinal());
        }
        return saldoTotal;
    }

    public List<Transacao> consultarTransacoes() {
        List<Transacao> transacoesOrdenadas = new ArrayList<>(transacoes);
        transacoesOrdenadas.sort(Comparator.comparing(Transacao::getData));
        return List.copyOf(transacoesOrdenadas);
    }

}
