package com.entity;

import java.util.Locale;

public class Hospede {
    private String nome;
    private int tipoQuarto;
    private int dias = 0;
    private double valorTotal;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome.toLowerCase(Locale.ROOT);
    }
    public int getTipoQuarto() {
        return tipoQuarto;
    }
    public void setTipoQuarto(int tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
