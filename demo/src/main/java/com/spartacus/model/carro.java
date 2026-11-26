package com.spartacus.model;

public class carro {

    private int id_carro_pk;
    private String modelo_carro;
    private double Potencia_motor;
    private String Tipo_motor;
    private int NumDeCilindros_motor;

    public carro(
        int id_carro_pk,
        String modelo_carro,
        double Potencia_motor,
        String Tipo_motor,
        int NumDeCilindros_motor
    ) {
        this.id_carro_pk = id_carro_pk;
        this.modelo_carro = modelo_carro;
        this.Potencia_motor = Potencia_motor;
        this.Tipo_motor = Tipo_motor;
        this.NumDeCilindros_motor = NumDeCilindros_motor;
    }

    public int getId_carro_pk() {
        return id_carro_pk;
    }

    public void setId_carro_pk(int id_carro_pk) {
        this.id_carro_pk = id_carro_pk;
    }

    public String getModelo_carro() {
        return modelo_carro;
    }

    public void setModelo_carro(String modelo_carro) {
        this.modelo_carro = modelo_carro;
    }

    public double getPotencia_motor() {
        return Potencia_motor;
    }

    public void setPotencia_motor(double Potencia_motor) {
        this.Potencia_motor = Potencia_motor;
    }

    public String getTipo_motor() {
        return Tipo_motor;
    }

    public void setTipo_motor(String Tipo_motor) {
        this.Tipo_motor = Tipo_motor;
    }

    public int getNumDeCilindros_motor() {
        return NumDeCilindros_motor;
    }

    public void setNumDeCilindros_motor(int NumDeCilindros_motor) {
        this.NumDeCilindros_motor = NumDeCilindros_motor;
    }
}