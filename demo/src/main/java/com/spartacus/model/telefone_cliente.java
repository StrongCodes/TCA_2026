package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_telefone_cliente;

public class telefone_cliente implements INTERFACE_telefone_cliente {

    private int id_TelefoneCliente_pk;
    private String telefone_TelefoneCliente;
    private int cliente_id_cliente_pk;

    public telefone_cliente(
        int id_TelefoneCliente_pk,
        String telefone_TelefoneCliente,
        int cliente_id_cliente_pk
    ) {
        this.id_TelefoneCliente_pk = id_TelefoneCliente_pk;
        this.telefone_TelefoneCliente = telefone_TelefoneCliente;
        this.cliente_id_cliente_pk = cliente_id_cliente_pk;
    }

    // GETTERS

    public int getId_TelefoneCliente_pk() {
        return id_TelefoneCliente_pk;
    }

    public String getTelefone_TelefoneCliente() {
        return telefone_TelefoneCliente;
    }

    public int getCliente_id_cliente_pk() {
        return cliente_id_cliente_pk;
    }

    // SETTERS

    public void setId_TelefoneCliente_pk(
        int id_TelefoneCliente_pk
    ) {
        this.id_TelefoneCliente_pk =
            id_TelefoneCliente_pk;
    }

    public void setTelefone_TelefoneCliente(
        String telefone_TelefoneCliente
    ) {
        this.telefone_TelefoneCliente =
            telefone_TelefoneCliente;
    }

    public void setCliente_id_cliente_pk(
        int cliente_id_cliente_pk
    ) {
        this.cliente_id_cliente_pk =
            cliente_id_cliente_pk;
    }
}