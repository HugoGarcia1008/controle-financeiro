package com.financeiro.controlefinanceiro.model;

import java.time.LocalDate;

public class Transacao {

    public enum Tipo { RECEITA, DESPESA }

    private int id;
    private String descricao;
    private double valor;
    private LocalDate data;
    private Tipo tipo;
    private Categoria categoria;

    public Transacao() {}

    public Transacao(String descricao, double valor, LocalDate data, Tipo tipo, Categoria categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.tipo = tipo;
        this.categoria = categoria;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
