package com.carolina.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ValidacaoNormalizacaoValor {

    private ValidacaoNormalizacaoValor() {
    }

    public static BigDecimal validarENormalizarValor(BigDecimal valor, String nomeDoCampo) {
        if (valor == null) {
            throw new IllegalArgumentException(nomeDoCampo + " não deve ser nulo");
        }

        BigDecimal valorVerificado;

        try {
            valorVerificado = valor.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(nomeDoCampo + " não pode possuir mais de duas casas decimais.", e);
        }
        return valorVerificado;
    }
}
