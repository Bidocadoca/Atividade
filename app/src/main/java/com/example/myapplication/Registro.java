
package com.example.myapplication;

public class Registro {

    private String nome;
    private String cidade;
    private String cor;

    public Registro(String nome, String cidade, String cor) {
        this.nome = nome;
        this.cidade = cidade;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public String getCor() {
        return cor;
    }
}
