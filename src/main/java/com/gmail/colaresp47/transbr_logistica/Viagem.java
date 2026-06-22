package com.gmail.colaresp47.transbr_logistica;

import java.io.Serializable;

public class Viagem implements Serializable {
    
    private Motorista motorista;
    private Veiculo veiculo;
    private Carga carga;
    private String status;

    public Viagem(Motorista motorista, Veiculo veiculo, Carga carga) {
        this.motorista = motorista;
        this.veiculo = veiculo;
        this.carga = carga;
        this.status = "PENDENTE";
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Carga getCarga() {
        return carga;
    }

    public String getStatus() {
        return status;
    }
    
    
    
    public void autorizar(){
        
        if(carga.getPeso() > veiculo.getCapacidadeMaximaPeso()){
            throw new ExcessoPesoException("Peso acima da capacidade do veiculo.");
        }
        
        if(carga instanceof CargaPerigosa){
            CargaPerigosa cp = (CargaPerigosa)carga;
        
            if(!cp.isLicencaAmbiental()){
                throw new LicencaAmbientalException("Licenca ambiental invalida");
            }
            
            if(!motorista.isMOPP()){
                throw new MOPPException("Motorista sem certificacao MOPP.");
            }
            
            if(!(veiculo instanceof CarretaTanque)){
                throw new VeiculoIncompativelException("Carga incompativel com o veiculo.");
            }
            
            CarretaTanque ct = (CarretaTanque)veiculo;
            if(!ct.isInspecaoAtiva()){
                throw new InspecaoAtivaException("Veiculo sem inspecao ativa.");
            }
            
            double seguro = cp.calcularSeguro();
            System.out.println("Seguro calculado: R$ " + seguro);
            
        }
        
        if(carga instanceof CargaRegular){
            CargaRegular cr = (CargaRegular)carga;
            if(cr.getValor() > 100000){
                double seguro = cr.calcularSeguro();
                System.out.println("Seguro calculado: R$ " + seguro);
            }
        }
       
        status = "AUTORIZADA";
    }

    @Override
    public String toString() {
        return "Viagem{" + "motorista=" + motorista + ", veiculo=" + 
                veiculo + ", carga=" + carga + ", status=" + status + '}';
    }
     
    
    
}
