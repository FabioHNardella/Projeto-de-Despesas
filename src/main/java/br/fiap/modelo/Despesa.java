package br.fiap.modelo;


import java.sql.Date;
import java.time.LocalDate;

public class Despesa {
    private long id;
    private String descricao;
    private double valor;
    private LocalDate data;
    private Categoria categoria;

    public Despesa(long id, String descricao, double valor, LocalDate data, Categoria categoria) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }
    public LocalDate getData() {
        return data;
    }
    public long getId() {
        return id;
    }
    public String getDescricao() {
        return descricao;
    }
    public Categoria getCategoria() {
        return categoria;
    }



}


