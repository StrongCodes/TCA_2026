package com.spartacus.interfaces;

public interface INTERFACE_carro {

    // GETTERS
    int getId_carro_pk();
    String getModelo_carro();
    double getPotencia_motor();
    String getTipo_motor();
    int getNumDeCilindros_motor();

    // SETTERS
    void setId_carro_pk(int id_carro_pk);
    void setModelo_carro(String modelo_carro);
    void setPotencia_motor(double Potencia_motor);
    void setTipo_motor(String Tipo_motor);
    void setNumDeCilindros_motor(int NumDeCilindros_motor);
}