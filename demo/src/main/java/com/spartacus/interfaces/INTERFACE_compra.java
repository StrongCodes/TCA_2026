package com.spartacus.interfaces;

import java.time.LocalDate;
import java.time.LocalTime;

public interface INTERFACE_compra {

    // GETTERS
    int getIdCompra_Compra();
    LocalDate getDataAgendadaParaColeta_compra();
    LocalDate getDataDeColeta_compra();
    LocalTime getHorarioAgendadoParaColeta_compra();
    LocalTime getHorarioDeColeta_compra();
    int getNumero_parcelas_compra();
    int getId_cliente_pk();
    int getId_carro_pk();

    // SETTERS
    void setIdCompra_Compra(int id_compra_pk);
    void setDataAgendadaParaColeta_compra(LocalDate DataAgendadaParaColeta_compra);
    void setDataDeColeta_compra(LocalDate DataDeColeta_compra);
    void setHorarioAgendadoParaColeta_compra(LocalTime HorarioAgendadoParaColeta_compra);
    void setHorarioDeColeta_compra(LocalTime HorarioDeColeta_compra);
    void setNumero_parcelas_compra(int Numero_parcelas_compra);
    void setId_cliente_pk(int id_cliente_pk);
    void setId_carro_pk(int id_carro_pk);
}
