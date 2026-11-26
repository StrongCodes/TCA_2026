package com.spartacus.model;

import com.spartacus.interfaces.INTERFACE_carroDisponivel;

public class carroDisponivel extends carro implements INTERFACE_carroDisponivel {

    private int ano_carro;
    private String cor_carro;
    private boolean Disponibilidade_carro;
    private Integer id_desconto_pk;
    private float nota_carroDisponivel;
    private float preco_carroDisponivel;

    public carroDisponivel(
        int id_carro_pk,
        String modelo_carro,
        double Potencia_motor,
        String Tipo_motor,
        int NumDeCilindros_motor,
        int ano_carro,
        String cor_carro,
        boolean Disponibilidade_carro,
        Integer id_desconto_pk,
        float nota_carroDisponivel,
        float preco_carroDisponivel
    ) {
        super(
            id_carro_pk,
            modelo_carro,
            Potencia_motor,
            Tipo_motor,
            NumDeCilindros_motor
        );

        this.ano_carro = ano_carro;
        this.cor_carro = cor_carro;
        this.Disponibilidade_carro = Disponibilidade_carro;
        this.id_desconto_pk = id_desconto_pk;
        this.nota_carroDisponivel = nota_carroDisponivel;
        this.preco_carroDisponivel = preco_carroDisponivel;
    }

    // GETTERS

    public int getAno_carro() {
        return ano_carro;
    }

    public String getCor_carro() {
        return cor_carro;
    }

    public boolean getDisponibilidade_carro() {
        return Disponibilidade_carro;
    }

    public Integer getId_desconto_pk() {
        return id_desconto_pk;
    }

    public float getNota_carroDisponivel() {
        return nota_carroDisponivel;
    }

    public float getPreco_carroDisponivel() {
        return preco_carroDisponivel;
    }

    // SETTERS

    public void setAno_carro(int ano_carro) {
        this.ano_carro = ano_carro;
    }

    public void setCor_carro(String cor_carro) {
        this.cor_carro = cor_carro;
    }

    public void setDisponibilidade_carro(boolean Disponibilidade_carro) {
        this.Disponibilidade_carro = Disponibilidade_carro;
    }

    public void setId_desconto_pk(Integer id_desconto_pk) {
        this.id_desconto_pk = id_desconto_pk;
    }

    public void setNota_carroDisponivel(float nota_carroDisponivel) {
        this.nota_carroDisponivel = nota_carroDisponivel;
    }

    public void setPreco_carroDisponivel(float preco_carroDisponivel) {
        this.preco_carroDisponivel = preco_carroDisponivel;
    }
}