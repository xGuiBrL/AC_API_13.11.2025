package com.example.ac_api_13112025.models;

public class HistorialItem {

    int id;
    String marca;
    String modelo;
    int ano;
    String combustivel;
    String valor;
    String referencia;
    String fecha;

    public HistorialItem(int id, String marca, String modelo, int ano, String combustivel, String valor, String referencia, String fecha) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.combustivel = combustivel;
        this.valor = valor;
        this.referencia = referencia;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public String getCombustivel() { return combustivel; }
    public String getValor() { return valor; }
    public String getReferencia() { return referencia; }
    public String getFecha() { return fecha; }
}
