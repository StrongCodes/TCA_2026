package com.spartacus.interfaces;

public interface INTERFACE_administrador {

    // GETTERS
    int getId_administrador_pk();
    String getNome_administrador();
    String getEmail_administrador();
    String getSenha_administrador();

    // SETTERS
    void setId_administrador_pk(int id_administrador_pk);
    void setNome_administrador(String nome_administrador);
    void setEmail_administrador(String email_administrador);
    void setSenha_administrador(String senha_administrador);
}