package com.example.nivelamentoprodutoclienteheitor;

import android.util.Log;

public class Fornecedor implements iCRUD {

    private String nome;
    private String cnpj;

    @Override
    public void incluir() {
        Log.i(Api.TAG, "incluir: Fornecedor");
    }

    @Override
    public void alternar() {
        Log.i(Api.TAG, "alternar: Fornecedor");
    }

    @Override
    public void deletar() {
        Log.i(Api.TAG, "deletar: Fornecedor");
    }

    @Override
    public void listar() {
        Log.i(Api.TAG, "listar: Fornecedor");
    }

    // getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}