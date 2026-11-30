package com.spartacus.model;

import java.time.LocalDate;
import com.spartacus.interfaces.INTERFACE_Desconto;

public class Desconto implements INTERFACE_Desconto {

    private int id_desconto_pk;
    private double porcentagem_desconto;
    private LocalDate data_inicio_desconto;
    private LocalDate data_final_desconto;

    public Desconto(
        int id_desconto_pk,
        double porcentagem_desconto,
        LocalDate data_inicio_desconto,
        LocalDate data_final_desconto
    ) {
        this.id_desconto_pk = id_desconto_pk;
        this.porcentagem_desconto = porcentagem_desconto;
        this.data_inicio_desconto = data_inicio_desconto;
        this.data_final_desconto = data_final_desconto;
    }

    // GETTERS

    public int getIdDesconto_Desconto() {
        return id_desconto_pk;
    }

    public double getPorcentagem_desconto() {
        return porcentagem_desconto;
    }

    public LocalDate getData_inicio_desconto() {
        return data_inicio_desconto;
    }

    public LocalDate getData_final_desconto() {
        return data_final_desconto;
    }

    // SETTERS

    public void setIdDesconto_Desconto(int id_desconto_pk) {
        this.id_desconto_pk = id_desconto_pk;
    }

    public void setPorcentagem_desconto(
        double porcentagem_desconto
    ) {
        this.porcentagem_desconto = porcentagem_desconto;
    }

    public void setData_inicio_desconto(
        LocalDate data_inicio_desconto
    ) {
        this.data_inicio_desconto = data_inicio_desconto;
    }

    public void setData_final_desconto(
        LocalDate data_final_desconto
    ) {
        this.data_final_desconto = data_final_desconto;
    }
}