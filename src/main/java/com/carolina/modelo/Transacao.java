package com.carolina.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carolina.util.ValidacaoNormalizacaoValor;

public class Transacao {
    private static final String NOME_DO_CAMPO = "O valor de transação";
    private final BigDecimal valor;
    private final LocalDate data;
    private final Categoria categoria;
    private final String descricao;

    public Transacao(BigDecimal valor, LocalDate data, Categoria categoria, String descricao) {
        this.valor = validarENormalizarValorTransacao(valor);

        validarData(data);
        this.data = data;

        validarCategoria(categoria);
        this.categoria = categoria;

        validarDescricao(descricao);
        this.descricao = descricao;
    }

    private BigDecimal validarENormalizarValorTransacao(BigDecimal valor) {
        BigDecimal validacaoNaonulo  = ValidacaoNormalizacaoValor.validarNaoNulo(valor, NOME_DO_CAMPO);
    
        if (validacaoNaonulo.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(NOME_DO_CAMPO + " deve ser maior que zero");
        }

        BigDecimal validacaoEscala = ValidacaoNormalizacaoValor.normalizarEscala(validacaoNaonulo, NOME_DO_CAMPO);
        return validacaoEscala;
    }

    private void validarData(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("A data não deve ser nula.");
        }
    }

    private void validarCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("A categoria não deve ser nula.");
        }
    }

    private void validarDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição não deve ser nula ou em branco.");
        }
    }

    // Getters

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal obterValorComSinal() {
        if (categoria.getTipo() == TipoTransacao.RECEITA) {
            return valor;
        }
        return valor.negate();
    }
}