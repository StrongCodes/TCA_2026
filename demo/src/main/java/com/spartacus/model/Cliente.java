package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_Cliente;

public class Cliente implements INTERFACE_Cliente {

    private int id_cliente_pk;
    private String nome_cliente;
    private String senha_cliente;
    private String email_cliente;
    private String cpf_cliente;

    public Cliente(
        int id_cliente_pk,
        String nome_cliente,
        String senha_cliente,
        String email_cliente,
        String cpf_cliente
    ) {
        this.id_cliente_pk = id_cliente_pk;
        this.nome_cliente = nome_cliente;
        this.senha_cliente = senha_cliente;
        this.email_cliente = email_cliente;
        this.cpf_cliente = cpf_cliente;
    }

    // GETTERS

    public int getId_cliente_pk() {
        return id_cliente_pk;
    }

    public String getNome_cliente() {
        return nome_cliente;
    }

    public String getSenha_cliente() {
        return senha_cliente;
    }

    public String getEmail_cliente() {
        return email_cliente;
    }

    public String getCpf_cliente() {
        return cpf_cliente;
    }

    // SETTERS

    public void setId_cliente_pk(int id_cliente_pk) {
        this.id_cliente_pk = id_cliente_pk;
    }

    public void setNome_cliente(String nome_cliente) {
        this.nome_cliente = nome_cliente;
    }

    public void setSenha_cliente(String senha_cliente) {
        this.senha_cliente = senha_cliente;
    }

    public void setEmail_cliente(String email_cliente) {
        this.email_cliente = email_cliente;
    }

    public void setCpf_cliente(String cpf_cliente) {
        this.cpf_cliente = cpf_cliente;
    }
}