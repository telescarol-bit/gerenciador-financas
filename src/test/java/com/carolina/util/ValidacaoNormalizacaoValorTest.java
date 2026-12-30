package com.carolina.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ValidacaoNormalizacaoValorTest {

    // ==============================
    // VALIDAÇÃO DE RECUSA DE VALORES
    // ==============================

    @Test
    void deveRecusarValorNulo(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.validarNaoNulo(null, "valor");
        });
        assertEquals("O campo valor não deve ser nulo.", e.getMessage());
    }

    @Test
    void deveRecusarNegativoEmMaiorOuIgualAZero(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.validarMaiorOuIgualAZero(new BigDecimal("-0.01"), "limite");
        });
        assertEquals("O campo limite deve ser maior ou igual a zero.", e.getMessage());
    }

    @Test
    void deveRecusarValorZero(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.validarMaiorQueZero(new BigDecimal("0"), "valor");
        });
        assertEquals("O campo valor deve ser maior que zero.", e.getMessage());
    }

    @Test
    void deveRecusarValorAbaixoDeZero(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.validarMaiorQueZero(new BigDecimal("-0.01"), "valor");
        });
        assertEquals("O campo valor deve ser maior que zero.", e.getMessage());
    }

    @Test
    void deveRecusarValorComMaisDeDuasCasasDecimais(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.normalizarEscala(new BigDecimal("0.001"), "taxa");
        });
        assertEquals("O campo taxa não pode possuir mais de duas casas decimais.", e.getMessage());
    }

    @Test
    void deveRecusarNegativoPrimeiro(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.validarNaoNegativoENormalizarValor(new BigDecimal("-0.001"), "valor");
        });
        assertEquals("O campo valor deve ser maior ou igual a zero.", e.getMessage());
    }

    @Test
    void deveRecusarZeroComEscalaMaiorQueDois(){
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            ValidacaoNormalizacaoValor.validarMaiorQueZeroENormalizarValor(new BigDecimal("0.000"), "valor");
        });
        assertEquals("O campo valor deve ser maior que zero.", e.getMessage());
    }

    // =================================
    // VALIDAÇÃO DE ACEITAÇÃO DE VALORES
    // =================================

    
    @Test
    void deveAceitarValorZero(){
        assertEquals(new BigDecimal("0"), ValidacaoNormalizacaoValor.validarMaiorOuIgualAZero(new BigDecimal("0"), "valor"));
    }

    @Test
    void deveAceitarValorAcimaDeZero(){
        assertEquals(new BigDecimal("0.01"), ValidacaoNormalizacaoValor.validarMaiorQueZero(new BigDecimal("0.01"), "valor"));
    }

    @Test
    void deveNormalizarAEscala(){
        assertEquals(new BigDecimal("10.50"), ValidacaoNormalizacaoValor.normalizarEscala(new BigDecimal("10.5"), "valor"));
    }

    @Test
    void deveAceitarValorZeroENormalizarEscala(){
        assertEquals(new BigDecimal("0.00"), ValidacaoNormalizacaoValor.validarNaoNegativoENormalizarValor(new BigDecimal("0"), "valor"));
    }

    @Test
    void deveAceitarValorMaiorQueZeroENormalizarEscala(){
        assertEquals(new BigDecimal("1.00"),ValidacaoNormalizacaoValor.validarMaiorQueZeroENormalizarValor(new BigDecimal("1"), "valor"));
    }
}
