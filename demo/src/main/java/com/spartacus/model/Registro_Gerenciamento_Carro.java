package com.spartacus.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Registro_Gerenciamento_Carro {

    private int id_registro_pk;
    private int administrador_id_administrador_pk;
    private int carro_id_carro_pk;
    private String descricao_gerenciamento_carro;
    private LocalDate data_gerenciamento_carro;
    private LocalTime hora_gerenciamento_carro;

    public Registro_Gerenciamento_Carro(
        int id_registro_pk,
        int administrador_id_administrador_pk,
        int carro_id_carro_pk,
        String descricao_gerenciamento_carro,
        LocalDate data_gerenciamento_carro,
        LocalTime hora_gerenciamento_carro
    ) {
        this.id_registro_pk = id_registro_pk;
        this.administrador_id_administrador_pk =
            administrador_id_administrador_pk;
        this.carro_id_carro_pk = carro_id_carro_pk;
        this.descricao_gerenciamento_carro =
            descricao_gerenciamento_carro;
        this.data_gerenciamento_carro = data_gerenciamento_carro;
        this.hora_gerenciamento_carro = hora_gerenciamento_carro;
    }

    public int getId_registro_pk() {
        return id_registro_pk;
    }

    public void setId_registro_pk(int id_registro_pk) {
        this.id_registro_pk = id_registro_pk;
    }

    public int getAdministrador_id_administrador_pk() {
        return administrador_id_administrador_pk;
    }

    public void setAdministrador_id_administrador_pk(
        int administrador_id_administrador_pk
    ) {
        this.administrador_id_administrador_pk =
            administrador_id_administrador_pk;
    }

    public int getCarro_id_carro_pk() {
        return carro_id_carro_pk;
    }

    public void setCarro_id_carro_pk(int carro_id_carro_pk) {
        this.carro_id_carro_pk = carro_id_carro_pk;
    }

    public String getDescricao_gerenciamento_carro() {
        return descricao_gerenciamento_carro;
    }

    public void setDescricao_gerenciamento_carro(
        String descricao_gerenciamento_carro
    ) {
        this.descricao_gerenciamento_carro =
            descricao_gerenciamento_carro;
    }

    public LocalDate getData_gerenciamento_carro() {
        return data_gerenciamento_carro;
    }

    public void setData_gerenciamento_carro(
        LocalDate data_gerenciamento_carro
    ) {
        this.data_gerenciamento_carro = data_gerenciamento_carro;
    }

    public LocalTime getHora_gerenciamento_carro() {
        return hora_gerenciamento_carro;
    }

    public void setHora_gerenciamento_carro(
        LocalTime hora_gerenciamento_carro
    ) {
        this.hora_gerenciamento_carro = hora_gerenciamento_carro;
    }
}