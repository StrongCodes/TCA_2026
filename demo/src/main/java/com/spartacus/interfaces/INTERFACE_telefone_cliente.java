package com.spartacus.interfaces;

public interface INTERFACE_telefone_cliente {

    // GETTERS
    int getId_TelefoneCliente_pk();
    String getTelefone_TelefoneCliente();
    int getCliente_id_cliente_pk();

    // SETTERS
    void setId_TelefoneCliente_pk(int id_TelefoneCliente_pk);
    void setTelefone_TelefoneCliente(String telefone_TelefoneCliente);
    void setCliente_id_cliente_pk(int cliente_id_cliente_pk);
}