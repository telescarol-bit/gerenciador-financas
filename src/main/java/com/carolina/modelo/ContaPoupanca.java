package com.carolina.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.carolina.util.ValidacaoNormalizacaoValor;

public class ContaPoupanca extends Conta implements Rentavel {
    private static final String NOME_DO_CAMPO = "A taxa";
    private final BigDecimal taxaRendimentoMensal; // Representação decimal do Percentual

    public ContaPoupanca(String nome, BigDecimal saldoInicial, BigDecimal taxa) {
        super(nome, saldoInicial);
        this.taxaRendimentoMensal = ValidacaoNormalizacaoValor.validarMaiorQueZero(taxa, NOME_DO_CAMPO);
    }

    @Override
    public BigDecimal estimarRendimento() {
        BigDecimal rendimento = calcularSaldo().multiply(taxaRendimentoMensal);
        return rendimento.setScale(2, RoundingMode.HALF_UP);
    }

    BigDecimal getTaxaRendimentoMensal() {
        return taxaRendimentoMensal;
    }
}
