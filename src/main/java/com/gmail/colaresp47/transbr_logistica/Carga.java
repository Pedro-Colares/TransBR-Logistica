package com.gmail.colaresp47.transbr_logistica;

import java.io.Serializable;

public abstract class Carga implements Serializable {
    
    protected int tipo;
    protected double peso;
    protected double valor;

    public Carga(int tipo, double peso, double valor) {
        this.tipo = tipo;
        this.peso = peso;
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    
    

    public Carga(double valor) {
        this.valor = valor;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Carga{" + "tipo=" + tipo + ", peso=" + peso + ", "
                + "valor=" + valor + '}';
    }
    
    
    
}
