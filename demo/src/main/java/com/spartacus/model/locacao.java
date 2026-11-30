package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_locacao;
import java.time.LocalDate;
import java.time.LocalTime;

public class locacao implements INTERFACE_locacao {

    private int id_locacao_pk;
    private LocalDate DataAgendadaParaColeta_locacao;
    private LocalTime HorarioAgendadoParaColeta_locacao;
    private LocalTime HorarioDeColeta_locacao;
    private LocalDate DataDeColeta_locacao;
    private int Numero_parcelas_locacao;
    private double Periodo_locacao;
    private int id_cliente_pk;
    private int id_carro_pk;

    public locacao(
        int id_locacao_pk,
        LocalDate DataAgendadaParaColeta_locacao,
        LocalTime HorarioAgendadoParaColeta_locacao,
        LocalTime HorarioDeColeta_locacao,
        LocalDate DataDeColeta_locacao,
        int Numero_parcelas_locacao,
        double Periodo_locacao,
        int id_cliente_pk,
        int id_carro_pk
    ) {
        this.id_locacao_pk = id_locacao_pk;
        this.DataAgendadaParaColeta_locacao =
            DataAgendadaParaColeta_locacao;
        this.HorarioAgendadoParaColeta_locacao =
            HorarioAgendadoParaColeta_locacao;
        this.HorarioDeColeta_locacao =
            HorarioDeColeta_locacao;
        this.DataDeColeta_locacao =
            DataDeColeta_locacao;
        this.Numero_parcelas_locacao =
            Numero_parcelas_locacao;
        this.Periodo_locacao =
            Periodo_locacao;
        this.id_cliente_pk = id_cliente_pk;
        this.id_carro_pk = id_carro_pk;
    }

    // GETTERS

    public int getIdLocacao_Locacao() {
        return id_locacao_pk;
    }

    public LocalDate getDataAgendadaParaColeta_locacao() {
        return DataAgendadaParaColeta_locacao;
    }

    public LocalTime getHorarioAgendadoParaColeta_locacao() {
        return HorarioAgendadoParaColeta_locacao;
    }

    public LocalTime getHorarioDeColeta_locacao() {
        return HorarioDeColeta_locacao;
    }

    public LocalDate getDataDeColeta_locacao() {
        return DataDeColeta_locacao;
    }

    public int getNumero_parcelas_locacao() {
        return Numero_parcelas_locacao;
    }

    public double getPeriodo_locacao() {
        return Periodo_locacao;
    }

    public int getId_cliente_pk() {
        return id_cliente_pk;
    }

    public int getId_carro_pk() {
        return id_carro_pk;
    }

    // SETTERS

    public void setIdLocacao_Locacao(int id_locacao_pk) {
        this.id_locacao_pk = id_locacao_pk;
    }

    public void setDataAgendadaParaColeta_locacao(
        LocalDate DataAgendadaParaColeta_locacao
    ) {
        this.DataAgendadaParaColeta_locacao =
            DataAgendadaParaColeta_locacao;
    }

    public void setHorarioAgendadoParaColeta_locacao(
        LocalTime HorarioAgendadoParaColeta_locacao
    ) {
        this.HorarioAgendadoParaColeta_locacao =
            HorarioAgendadoParaColeta_locacao;
    }

    public void setHorarioDeColeta_locacao(
        LocalTime HorarioDeColeta_locacao
    ) {
        this.HorarioDeColeta_locacao =
            HorarioDeColeta_locacao;
    }

    public void setDataDeColeta_locacao(
        LocalDate DataDeColeta_locacao
    ) {
        this.DataDeColeta_locacao =
            DataDeColeta_locacao;
    }

    public void setNumero_parcelas_locacao(
        int Numero_parcelas_locacao
    ) {
        this.Numero_parcelas_locacao =
            Numero_parcelas_locacao;
    }

    public void setPeriodo_locacao(double Periodo_locacao) {
        this.Periodo_locacao = Periodo_locacao;
    }

    public void setId_cliente_pk(int id_cliente_pk) {
        this.id_cliente_pk = id_cliente_pk;
    }

    public void setId_carro_pk(int id_carro_pk) {
        this.id_carro_pk = id_carro_pk;
    }
}