package com.carolina.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Conta {
    private final String nome;
    private final BigDecimal saldoInicial;
    private final List<Transacao> transacoes = new ArrayList<>();

    public Conta(String nome, BigDecimal saldoInicial) {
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
        if (saldoInicial == null) {
            throw new IllegalArgumentException("O saldo inicial não deve ser nulo");
        }

        BigDecimal valorVerificado;
        try {
            valorVerificado = saldoInicial.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("O saldo inicial não pode possuir mais de duas casas decimais.", e);
        }

        if (valorVerificado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O saldo inicial deve ser maior ou igual a zero");
        }
        return valorVerificado;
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
        return List.copyOf(transacoes);
    }

}
