package com.spartacus.interfaces;

import java.time.LocalDate;

public interface INTERFACE_desconto {

    // GETTERS
    int getIdDesconto_Desconto();
    double getPorcentagem_desconto();
    LocalDate getData_inicio_desconto();
    LocalDate getData_final_desconto();

    // SETTERS
    void setIdDesconto_Desconto(int id_desconto_pk);
    void setPorcentagem_desconto(double porcentagem_desconto);
    void setData_inicio_desconto(LocalDate data_inicio_desconto);
    void setData_final_desconto(LocalDate data_final_desconto);
}