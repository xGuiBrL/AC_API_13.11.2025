package com.example.ac_api_13112025.models;

public class Marca {
    String codigo;
    String nome;

    public Marca(String codigo, String nome){
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
}
