package com.spartacus.interfaces;

import java.time.LocalDate;
import java.time.LocalTime;

public interface INTERFACE_parcela {

    // GETTERS
    int getId_parcela_pk();
    int getNumeroDeParcelas_parcela();
    LocalDate getDataDeVencimento_parcela();
    String getStatus_parcela();
    Integer getLocacao_id_locacao_pk();
    Integer getCompra_id_compra_pk();
    double getValorTotal_parcela();
    double getValorDeEntrada_parcela();
    String getMetodoDePagamento_parcela();
    LocalDate getDataDePagamento_parcela();
    LocalTime getHorarioDePagamento_parcela();

    // SETTERS
    void setId_parcela_pk(int id_parcela_pk);
    void setNumeroDeParcelas_parcela(int NumeroDeParcelas_parcela);
    void setDataDeVencimento_parcela(LocalDate DataDeVencimento_parcela);
    void setStatus_parcela(String status_parcela);
    void setLocacao_id_locacao_pk(Integer locacao_id_locacao_pk);
    void setCompra_id_compra_pk(Integer compra_id_compra_pk);
    void setValorTotal_parcela(double ValorTotal_parcela);
    void setValorDeEntrada_parcela(double ValorDeEntrada_parcela);
    void setMetodoDePagamento_parcela(String MetodoDePagamento_parcela);
    void setDataDePagamento_parcela(LocalDate DataDePagamento_parcela);
    void setHorarioDePagamento_parcela(LocalTime HorarioDePagamento_parcela);
}