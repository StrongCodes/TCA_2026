package com.spartacus.interfaces;

import java.time.LocalDate;
import java.time.LocalTime;

public interface INTERFACE_Locacao {

    // GETTERS
    int getIdLocacao_Locacao();
    LocalDate getDataAgendadaParaColeta_locacao();
    LocalTime getHorarioAgendadoParaColeta_locacao();
    LocalTime getHorarioDeColeta_locacao();
    LocalDate getDataDeColeta_locacao();
    double getPeriodo_locacao();
    int getNumero_parcelas_locacao();
    int getId_cliente_pk();
    int getId_carro_pk();

    // SETTERS
    void setIdLocacao_Locacao(int id_locacao_pk);
    void setDataAgendadaParaColeta_locacao(LocalDate DataAgendadaParaColeta_locacao);
    void setHorarioAgendadoParaColeta_locacao(LocalTime HorarioAgendadoParaColeta_locacao);
    void setHorarioDeColeta_locacao(LocalTime HorarioDeColeta_locacao);
    void setDataDeColeta_locacao(LocalDate DataDeColeta_locacao);
    void setPeriodo_locacao(double Periodo_locacao);
    void setNumero_parcelas_locacao(int Numero_parcelas_locacao);
    void setId_cliente_pk(int id_cliente_pk);
    void setId_carro_pk(int id_carro_pk);
}