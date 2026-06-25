package com.gmail.colaresp47.transbr_logistica;

import java.io.Serializable;

public abstract class Veiculo implements Serializable {
    
    protected int modelo;
    protected String placa;
    protected double capacidadeMaximaPeso;

    public Veiculo(int modelo, String placa, double capacidadeMaximaPeso) {
        this.modelo = modelo;
        this.placa = placa;
        this.capacidadeMaximaPeso = capacidadeMaximaPeso;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getCapacidadeMaximaPeso() {
        return capacidadeMaximaPeso;
    }

    public void setCapacidadeMaximaPeso(double capacidadeMaximaPeso) {
        this.capacidadeMaximaPeso = capacidadeMaximaPeso;
    }

    @Override
    public String toString() {
        return "Veiculo{" + "modelo=" + modelo + ", placa=" + placa + ", "
                + "capacidadeMaximaPeso=" + capacidadeMaximaPeso + '}';
    }
    
    
    
}
