package com.gmail.colaresp47.transbr_logistica;

public class CargaRegular extends Carga implements Seguravel {

    public CargaRegular(int tipo, double peso, double valor) {
        super(tipo, peso, valor);
    }
    
    @Override
    public double calcularSeguro(){
        if(this.valor > 100000){
            return valor * 0.1;
        }
        return 0;
    }
    
}
