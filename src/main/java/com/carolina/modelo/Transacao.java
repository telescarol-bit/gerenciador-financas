package com.carolina.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transacao {

    private final BigDecimal valor;
    private final LocalDate data;
    private final Categoria categoria;
    private final String descricao;

    public Transacao(BigDecimal valor, LocalDate data, Categoria categoria, String descricao) {
        validarValor(valor);
        this.valor = valor;

        validarData(data);
        this.data = data;

        validarCategoria(categoria);
        this.categoria = categoria;

        validarDescricao(descricao);
        this.descricao = descricao;
    }

    private void validarValor(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor não deve ser nulo");
        } 
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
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
            throw new IllegalArgumentException("A descrição não deve ser nula ou vazia.");
        }
    }

    // GETTERS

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