package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_Reembolso;
import java.time.LocalDate;
import java.time.LocalTime;

public class Reembolso implements INTERFACE_Reembolso {

    private int id_Reembolso_pk;
    private double valor_Reembolso;
    private LocalDate DataSoli_Reembolso;
    private LocalTime HoraSoli_Reembolso;
    private LocalDate Data_Reembolso;
    private LocalTime Hora_Reembolso;
    private Integer compra_id_compra_pk;
    private Integer locacao_id_locacao_pk;
    private int cliente_id_cliente_pk;

    public Reembolso(
        int id_Reembolso_pk,
        double valor_Reembolso,
        LocalDate DataSoli_Reembolso,
        LocalTime HoraSoli_Reembolso,
        LocalDate Data_Reembolso,
        LocalTime Hora_Reembolso,
        Integer compra_id_compra_pk,
        Integer locacao_id_locacao_pk,
        int cliente_id_cliente_pk
    ) {
        this.id_Reembolso_pk = id_Reembolso_pk;
        this.valor_Reembolso = valor_Reembolso;
        this.DataSoli_Reembolso = DataSoli_Reembolso;
        this.HoraSoli_Reembolso = HoraSoli_Reembolso;
        this.Data_Reembolso = Data_Reembolso;
        this.Hora_Reembolso = Hora_Reembolso;
        this.compra_id_compra_pk = compra_id_compra_pk;
        this.locacao_id_locacao_pk = locacao_id_locacao_pk;
        this.cliente_id_cliente_pk = cliente_id_cliente_pk;
    }

    // GETTERS

    public int getId_Reembolso_pk() {
        return id_Reembolso_pk;
    }

    public double getValor_Reembolso() {
        return valor_Reembolso;
    }

    public LocalDate getDataSoli_Reembolso() {
        return DataSoli_Reembolso;
    }

    public LocalTime getHoraSoli_Reembolso() {
        return HoraSoli_Reembolso;
    }

    public LocalDate getData_Reembolso() {
        return Data_Reembolso;
    }

    public LocalTime getHora_Reembolso() {
        return Hora_Reembolso;
    }

    public Integer getCompra_id_compra_pk() {
        return compra_id_compra_pk;
    }

    public Integer getLocacao_id_locacao_pk() {
        return locacao_id_locacao_pk;
    }

    public int getCliente_id_cliente_pk() {
        return cliente_id_cliente_pk;
    }

    // SETTERS

    public void setId_Reembolso_pk(int id_Reembolso_pk) {
        this.id_Reembolso_pk = id_Reembolso_pk;
    }

    public void setValor_Reembolso(double valor_Reembolso) {
        this.valor_Reembolso = valor_Reembolso;
    }

    public void setDataSoli_Reembolso(
        LocalDate DataSoli_Reembolso
    ) {
        this.DataSoli_Reembolso = DataSoli_Reembolso;
    }

    public void setHoraSoli_Reembolso(
        LocalTime HoraSoli_Reembolso
    ) {
        this.HoraSoli_Reembolso = HoraSoli_Reembolso;
    }

    public void setData_Reembolso(
        LocalDate Data_Reembolso
    ) {
        this.Data_Reembolso = Data_Reembolso;
    }

    public void setHora_Reembolso(
        LocalTime Hora_Reembolso
    ) {
        this.Hora_Reembolso = Hora_Reembolso;
    }

    public void setCompra_id_compra_pk(
        Integer compra_id_compra_pk
    ) {
        this.compra_id_compra_pk = compra_id_compra_pk;
    }

    public void setLocacao_id_locacao_pk(
        Integer locacao_id_locacao_pk
    ) {
        this.locacao_id_locacao_pk = locacao_id_locacao_pk;
    }

    public void setCliente_id_cliente_pk(
        int cliente_id_cliente_pk
    ) {
        this.cliente_id_cliente_pk =
            cliente_id_cliente_pk;
    }
}