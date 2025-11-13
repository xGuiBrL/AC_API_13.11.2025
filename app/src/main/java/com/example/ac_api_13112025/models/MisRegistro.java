package com.example.ac_api_13112025.models;

public class MisRegistro {

    int id;
    String nombre;
    String modelo;
    int ano;
    String combustible;
    String valor;
    String referencia;

    public MisRegistro(int id, String nombre, String modelo, int ano, String combustible, String valor, String referencia) {
        this.id = id;
        this.nombre = nombre;
        this.modelo = modelo;
        this.ano = ano;
        this.combustible = combustible;
        this.valor = valor;
        this.referencia = referencia;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public String getCombustible() { return combustible; }
    public String getValor() { return valor; }
    public String getReferencia() { return referencia; }
}
