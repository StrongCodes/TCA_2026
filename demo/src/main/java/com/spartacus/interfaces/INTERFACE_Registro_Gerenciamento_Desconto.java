package com.spartacus.interfaces;

import java.time.LocalDate;
import java.time.LocalTime;

public interface INTERFACE_Registro_Gerenciamento_Desconto {

    // GETTERS
    int getId_registro_pk();
    String getTipoAcao_registro();
    LocalDate getData_registro();
    LocalTime getHora_registro();
    int getDesconto_id_desconto_pk();
    int getAdministrador_id_administrador_pk();

    // SETTERS
    void setId_registro_pk(int id_registro_pk);
    void setTipoAcao_registro(String tipoAcao_registro);
    void setData_registro(LocalDate data_registro);
    void setHora_registro(LocalTime hora_registro);
    void setDesconto_id_desconto_pk(int desconto_id_desconto_pk);
    void setAdministrador_id_administrador_pk(int administrador_id_administrador_pk);
}