package com.spartacus.interfaces;

import java.math.BigDecimal;

public interface INTERFACE_CarroDisponivel {

    // GETTERS
    int getAno_carro();
    String getCor_carro();
    boolean getDisponibilidade_carro();
    Integer getId_desconto_pk();
    BigDecimal getPreco_carroDisponivel();

    // SETTERS
    void setAno_carro(int ano_carro);
    void setCor_carro(String cor_carro);
    void setDisponibilidade_carro(boolean Disponibilidade_carro);
    void setId_desconto_pk(Integer id_desconto_pk);
    void setPreco_carroDisponivel(BigDecimal preco_carroDisponivel);
}