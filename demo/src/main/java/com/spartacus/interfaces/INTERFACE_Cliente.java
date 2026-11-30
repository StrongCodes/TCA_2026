package com.spartacus.interfaces;

public interface INTERFACE_Cliente {

    // GETTERS
    int getId_cliente_pk();
    String getNome_cliente();
    String getSenha_cliente();
    String getEmail_cliente();
    String getCpf_cliente();

    // SETTERS
    void setId_cliente_pk(int id_cliente_pk);
    void setNome_cliente(String nome_cliente);
    void setSenha_cliente(String senha_cliente);
    void setEmail_cliente(String email_cliente);
    void setCpf_cliente(String cpf_cliente);
}