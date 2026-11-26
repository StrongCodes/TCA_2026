package com.spartacus.interfaces;

import java.time.LocalDate;
import java.time.LocalTime;

public interface INTERFACE_reembolso {

    // GETTERS
    int getId_Reembolso_pk();
    double getValor_Reembolso();
    LocalDate getDataSoli_Reembolso();
    LocalTime getHoraSoli_Reembolso();
    LocalDate getData_Reembolso();
    LocalTime getHora_Reembolso();
    Integer getCompra_id_compra_pk();
    Integer getLocacao_id_locacao_pk();
    int getCliente_id_cliente_pk();

    // SETTERS
    void setId_Reembolso_pk(int id_Reembolso_pk);
    void setValor_Reembolso(double valor_Reembolso);
    void setDataSoli_Reembolso(LocalDate DataSoli_Reembolso);
    void setHoraSoli_Reembolso(LocalTime HoraSoli_Reembolso);
    void setData_Reembolso(LocalDate Data_Reembolso);
    void setHora_Reembolso(LocalTime Hora_Reembolso);
    void setCompra_id_compra_pk(Integer compra_id_compra_pk);
    void setLocacao_id_locacao_pk(Integer locacao_id_locacao_pk);
    void setCliente_id_cliente_pk(int cliente_id_cliente_pk);
}