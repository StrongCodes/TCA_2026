package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_Compra;
import java.time.LocalDate;
import java.time.LocalTime;

public class Compra implements INTERFACE_Compra {

    private int id_compra_pk;
    private LocalDate DataAgendadaParaColeta_compra;
    private LocalDate DataDeColeta_compra;
    private LocalTime HorarioAgendadoParaColeta_compra;
    private LocalTime HorarioDeColeta_compra;
    private int Numero_parcelas_compra;
    private int id_cliente_pk;
    private int id_carro_pk;

    public Compra(
        int id_compra_pk,
        LocalDate DataAgendadaParaColeta_compra,
        LocalDate DataDeColeta_compra,
        LocalTime HorarioAgendadoParaColeta_compra,
        LocalTime HorarioDeColeta_compra,
        int Numero_parcelas_compra,
        int id_cliente_pk,
        int id_carro_pk
    ) {
        this.id_compra_pk = id_compra_pk;
        this.DataAgendadaParaColeta_compra =
            DataAgendadaParaColeta_compra;
        this.DataDeColeta_compra =
            DataDeColeta_compra;
        this.HorarioAgendadoParaColeta_compra =
            HorarioAgendadoParaColeta_compra;
        this.HorarioDeColeta_compra =
            HorarioDeColeta_compra;
        this.Numero_parcelas_compra =
            Numero_parcelas_compra;
        this.id_cliente_pk = id_cliente_pk;
        this.id_carro_pk = id_carro_pk;
    }

    // GETTERS

    public int getIdCompra_Compra() {
        return id_compra_pk;
    }

    public LocalDate getDataAgendadaParaColeta_compra() {
        return DataAgendadaParaColeta_compra;
    }

    public LocalDate getDataDeColeta_compra() {
        return DataDeColeta_compra;
    }

    public LocalTime getHorarioAgendadoParaColeta_compra() {
        return HorarioAgendadoParaColeta_compra;
    }

    public LocalTime getHorarioDeColeta_compra() {
        return HorarioDeColeta_compra;
    }

    public int getNumero_parcelas_compra() {
        return Numero_parcelas_compra;
    }

    public int getId_cliente_pk() {
        return id_cliente_pk;
    }

    public int getId_carro_pk() {
        return id_carro_pk;
    }

    // SETTERS

    public void setIdCompra_Compra(int id_compra_pk) {
        this.id_compra_pk = id_compra_pk;
    }

    public void setDataAgendadaParaColeta_compra(
        LocalDate DataAgendadaParaColeta_compra
    ) {
        this.DataAgendadaParaColeta_compra =
            DataAgendadaParaColeta_compra;
    }

    public void setDataDeColeta_compra(
        LocalDate DataDeColeta_compra
    ) {
        this.DataDeColeta_compra =
            DataDeColeta_compra;
    }

    public void setHorarioAgendadoParaColeta_compra(
        LocalTime HorarioAgendadoParaColeta_compra
    ) {
        this.HorarioAgendadoParaColeta_compra =
            HorarioAgendadoParaColeta_compra;
    }

    public void setHorarioDeColeta_compra(
        LocalTime HorarioDeColeta_compra
    ) {
        this.HorarioDeColeta_compra =
            HorarioDeColeta_compra;
    }

    public void setNumero_parcelas_compra(
        int Numero_parcelas_compra
    ) {
        this.Numero_parcelas_compra =
            Numero_parcelas_compra;
    }

    public void setId_cliente_pk(int id_cliente_pk) {
        this.id_cliente_pk = id_cliente_pk;
    }

    public void setId_carro_pk(int id_carro_pk) {
        this.id_carro_pk = id_carro_pk;
    }
}