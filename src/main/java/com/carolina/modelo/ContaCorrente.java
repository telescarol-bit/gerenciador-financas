package com.carolina.modelo;

import java.math.BigDecimal;
import com.carolina.util.ValidacaoNormalizacaoValor;

public class ContaCorrente extends Conta {
    private static final String NOME_DO_CAMPO = "limite";
    private final BigDecimal limite;

    public ContaCorrente(String nome, BigDecimal saldoInicial, BigDecimal limite) {
        super(nome, saldoInicial);
        BigDecimal limiteVerificado = ValidacaoNormalizacaoValor.validarNaoNegativoENormalizarValor(limite,
                NOME_DO_CAMPO);
        this.limite = limiteVerificado;
    }

    @Override
    public BigDecimal calcularSaldoDisponivel() {
        return calcularSaldo().add(limite);
    }

    public BigDecimal getLimite(){
        return limite;
    }
}
