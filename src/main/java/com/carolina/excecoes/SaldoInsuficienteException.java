package com.carolina.excecoes;

import java.math.BigDecimal;

public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(BigDecimal saldoDisponivel, BigDecimal valorTransacao) {
        super("Transação não realizada. Saldo disponível R$ " + saldoDisponivel + ". Valor transação: R$ " + valorTransacao + ".");
    }
}
