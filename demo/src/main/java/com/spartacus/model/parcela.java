package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_parcela;
import java.time.LocalDate;
import java.time.LocalTime;

public class parcela implements INTERFACE_parcela {

    private int id_parcela_pk;
    private int NumeroDeParcelas_parcela;
    private LocalDate DataDeVencimento_parcela;
    private String status_parcela;
    private Integer locacao_id_locacao_pk;
    private Integer compra_id_compra_pk;

    private double ValorTotal_parcela;
    private double ValorDeEntrada_parcela;
    private String MetodoDePagamento_parcela;
    private LocalDate DataDePagamento_parcela;
    private LocalTime HorarioDePagamento_parcela;

    public parcela(
        int id_parcela_pk,
        int NumeroDeParcelas_parcela,
        LocalDate DataDeVencimento_parcela,
        String status_parcela,
        Integer locacao_id_locacao_pk,
        Integer compra_id_compra_pk,
        double ValorTotal_parcela,
        double ValorDeEntrada_parcela,
        String MetodoDePagamento_parcela,
        LocalDate DataDePagamento_parcela,
        LocalTime HorarioDePagamento_parcela
    ) {
        this.id_parcela_pk = id_parcela_pk;
        this.NumeroDeParcelas_parcela = NumeroDeParcelas_parcela;
        this.DataDeVencimento_parcela = DataDeVencimento_parcela;
        this.status_parcela = status_parcela;
        this.locacao_id_locacao_pk = locacao_id_locacao_pk;
        this.compra_id_compra_pk = compra_id_compra_pk;
        this.ValorTotal_parcela = ValorTotal_parcela;
        this.ValorDeEntrada_parcela = ValorDeEntrada_parcela;
        this.MetodoDePagamento_parcela = MetodoDePagamento_parcela;
        this.DataDePagamento_parcela = DataDePagamento_parcela;
        this.HorarioDePagamento_parcela = HorarioDePagamento_parcela;
    }

    // GETTERS

    public int getId_parcela_pk() {
        return id_parcela_pk;
    }

    public int getNumeroDeParcelas_parcela() {
        return NumeroDeParcelas_parcela;
    }

    public LocalDate getDataDeVencimento_parcela() {
        return DataDeVencimento_parcela;
    }

    public String getStatus_parcela() {
        return status_parcela;
    }

    public Integer getLocacao_id_locacao_pk() {
        return locacao_id_locacao_pk;
    }

    public Integer getCompra_id_compra_pk() {
        return compra_id_compra_pk;
    }

    public double getValorTotal_parcela() {
        return ValorTotal_parcela;
    }

    public double getValorDeEntrada_parcela() {
        return ValorDeEntrada_parcela;
    }

    public String getMetodoDePagamento_parcela() {
        return MetodoDePagamento_parcela;
    }

    public LocalDate getDataDePagamento_parcela() {
        return DataDePagamento_parcela;
    }

    public LocalTime getHorarioDePagamento_parcela() {
        return HorarioDePagamento_parcela;
    }

    // SETTERS

    public void setId_parcela_pk(int id_parcela_pk) {
        this.id_parcela_pk = id_parcela_pk;
    }

    public void setNumeroDeParcelas_parcela(
        int NumeroDeParcelas_parcela
    ) {
        this.NumeroDeParcelas_parcela = NumeroDeParcelas_parcela;
    }

    public void setDataDeVencimento_parcela(
        LocalDate DataDeVencimento_parcela
    ) {
        this.DataDeVencimento_parcela =
            DataDeVencimento_parcela;
    }

    public void setStatus_parcela(String status_parcela) {
        this.status_parcela = status_parcela;
    }

    public void setLocacao_id_locacao_pk(
        Integer locacao_id_locacao_pk
    ) {
        this.locacao_id_locacao_pk =
            locacao_id_locacao_pk;
    }

    public void setCompra_id_compra_pk(
        Integer compra_id_compra_pk
    ) {
        this.compra_id_compra_pk =
            compra_id_compra_pk;
    }

    public void setValorTotal_parcela(
        double ValorTotal_parcela
    ) {
        this.ValorTotal_parcela = ValorTotal_parcela;
    }

    public void setValorDeEntrada_parcela(
        double ValorDeEntrada_parcela
    ) {
        this.ValorDeEntrada_parcela =
            ValorDeEntrada_parcela;
    }

    public void setMetodoDePagamento_parcela(
        String MetodoDePagamento_parcela
    ) {
        this.MetodoDePagamento_parcela =
            MetodoDePagamento_parcela;
    }

    public void setDataDePagamento_parcela(
        LocalDate DataDePagamento_parcela
    ) {
        this.DataDePagamento_parcela =
            DataDePagamento_parcela;
    }

    public void setHorarioDePagamento_parcela(
        LocalTime HorarioDePagamento_parcela
    ) {
        this.HorarioDePagamento_parcela =
            HorarioDePagamento_parcela;
    }
}