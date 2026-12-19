package com.carolina.modelo;

public enum Categoria {
    SALARIO(TipoTransacao.RECEITA),
    PENSAO_RECEBIDA(TipoTransacao.RECEITA),
    ALIMENTACAO(TipoTransacao.DESPESA),
    REMEDIO(TipoTransacao.DESPESA),
    CASA(TipoTransacao.DESPESA),
    CARRO(TipoTransacao.DESPESA),
    RENDIMENTO(TipoTransacao.RECEITA);

    private final TipoTransacao tipo;

    Categoria (TipoTransacao tipo) {
        this.tipo=tipo;
    }
    
    public TipoTransacao getTipo() {
        return tipo;
    }
}
