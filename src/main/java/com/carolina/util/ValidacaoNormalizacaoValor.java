package com.carolina.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ValidacaoNormalizacaoValor {

    private ValidacaoNormalizacaoValor() {
    }

    public static BigDecimal validarNaoNulo(BigDecimal valor, String nomeDoCampo) {
        if (valor == null) {
            throw new IllegalArgumentException("O campo " + nomeDoCampo + " não deve ser nulo.");
        }
        return valor;
    }

    public static BigDecimal validarMaiorOuIgualAZero(BigDecimal valor, String nomeDoCampo) {
        BigDecimal valorNaoNulo = validarNaoNulo(valor, nomeDoCampo);
        if (valorNaoNulo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O campo " + nomeDoCampo + " deve ser maior ou igual a zero.");
        }
        return valorNaoNulo;
    }

    public static BigDecimal validarMaiorQueZero(BigDecimal valor, String nomeDoCampo) {
        BigDecimal valorNaoNulo = validarNaoNulo(valor, nomeDoCampo);
        if (valorNaoNulo.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O campo " + nomeDoCampo + " deve ser maior que zero.");
        }
        return valorNaoNulo;
    }

    public static BigDecimal normalizarEscala(BigDecimal valor, String nomeDoCampo) {
        BigDecimal valorNaoNulo = validarNaoNulo(valor, nomeDoCampo);
        BigDecimal valorVerificado;
        try {
            valorVerificado = valorNaoNulo.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException(
                    "O campo " + nomeDoCampo + " não pode possuir mais de duas casas decimais.", e);
        }
        return valorVerificado;
    }

    public static BigDecimal validarNaoNegativoENormalizarValor(BigDecimal valor, String nomeDoCampo) {
        return normalizarEscala(validarMaiorOuIgualAZero(valor, nomeDoCampo), nomeDoCampo);
    }

    public static BigDecimal validarMaiorQueZeroENormalizarValor(BigDecimal valor, String nomeDoCampo) {
        return normalizarEscala(validarMaiorQueZero(valor, nomeDoCampo), nomeDoCampo);
    }
}
