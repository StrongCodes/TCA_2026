package com.spartacus.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Registro_Gerenciamento_Carro_Disponivel {

    private int id_registro_pk;
    private String tipoAcao_registro;
    private LocalDate data_registro;
    private LocalTime hora_registro;
    private int carroDisponivel_id_carro_pk;
    private int administrador_id_administrador_pk;

    public Registro_Gerenciamento_Carro_Disponivel(
        int id_registro_pk,
        String tipoAcao_registro,
        LocalDate data_registro,
        LocalTime hora_registro,
        int carroDisponivel_id_carro_pk,
        int administrador_id_administrador_pk
    ) {
        this.id_registro_pk = id_registro_pk;
        this.tipoAcao_registro = tipoAcao_registro;
        this.data_registro = data_registro;
        this.hora_registro = hora_registro;
        this.carroDisponivel_id_carro_pk = carroDisponivel_id_carro_pk;
        this.administrador_id_administrador_pk = administrador_id_administrador_pk;
    }

    public int getId_registro_pk() {
        return id_registro_pk;
    }

    public void setId_registro_pk(int id_registro_pk) {
        this.id_registro_pk = id_registro_pk;
    }

    public String getTipoAcao_registro() {
        return tipoAcao_registro;
    }

    public void setTipoAcao_registro(String tipoAcao_registro) {
        this.tipoAcao_registro = tipoAcao_registro;
    }

    public LocalDate getData_registro() {
        return data_registro;
    }

    public void setData_registro(LocalDate data_registro) {
        this.data_registro = data_registro;
    }

    public LocalTime getHora_registro() {
        return hora_registro;
    }

    public void setHora_registro(LocalTime hora_registro) {
        this.hora_registro = hora_registro;
    }

    public int getCarroDisponivel_id_carro_pk() {
        return carroDisponivel_id_carro_pk;
    }

    public void setCarroDisponivel_id_carro_pk(int carroDisponivel_id_carro_pk) {
        this.carroDisponivel_id_carro_pk = carroDisponivel_id_carro_pk;
    }

    public int getAdministrador_id_administrador_pk() {
        return administrador_id_administrador_pk;
    }

    public void setAdministrador_id_administrador_pk(int administrador_id_administrador_pk) {
        this.administrador_id_administrador_pk = administrador_id_administrador_pk;
    }
}