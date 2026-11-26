package com.spartacus.interfaces;

public interface INTERFACE_carroDisponivel {

    // GETTERS
    int getAno_carro();
    String getCor_carro();
    boolean getDisponibilidade_carro();
    Integer getId_desconto_pk();
    float getNota_carroDisponivel();
    float getPreco_carroDisponivel();

    // SETTERS
    void setAno_carro(int ano_carro);
    void setCor_carro(String cor_carro);
    void setDisponibilidade_carro(boolean Disponibilidade_carro);
    void setId_desconto_pk(Integer id_desconto_pk);
    void setNota_carroDisponivel(float nota_carroDisponivel);
    void setPreco_carroDisponivel(float preco_carroDisponivel);
}