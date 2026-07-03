package com.gmail.colaresp47.transbr_logistica;

import java.io.Serializable;
import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class GerenciadorLogistica implements Serializable {

    ArrayList<Motorista> listaMotoristas;
    ArrayList<Veiculo> listaVeiculos;
    ArrayList<Carga> listaCargas;
    ArrayList<Viagem> listaViagens;

    public GerenciadorLogistica() {
        listaMotoristas = new ArrayList<>();
        listaVeiculos = new ArrayList<>();
        listaCargas = new ArrayList<>();
        listaViagens = new ArrayList<>();
    }

    public ArrayList<Motorista> getListaMotoristas() {
        return listaMotoristas;
    }

    public ArrayList<Veiculo> getListaVeiculos() {
        return listaVeiculos;
    }

    public ArrayList<Carga> getListaCargas() {
        return listaCargas;
    }

    public ArrayList<Viagem> getListaViagens() {
        return listaViagens;
    }
    
    public void adicionarMotorista(Motorista m) throws DadosRepetidosException{
        
        for(Motorista motorista: listaMotoristas){
            if(motorista.getCnh().equals(m.getCnh())){
                throw new DadosRepetidosException("CNH ja cadastrada.");
            }
        }
        
        listaMotoristas.add(m);
    }

    public void adicionarVeiculo(Veiculo v) throws DadosRepetidosException{
        
        for(Veiculo veiculo: listaVeiculos){
            if(veiculo.getPlaca().equals(v.getPlaca())){
                throw new DadosRepetidosException("Placa ja cadastrada.");
            }
        }
        
        listaVeiculos.add(v);
    }

    public void adicionarCarga(Carga c) {
        listaCargas.add(c);
    }

    public void adicionarViagem(Viagem t) {
        listaViagens.add(t);
    }
    
    public void salvarDados(){
        
        try{
            FileOutputStream arquivo = new FileOutputStream("transbr_dados.dat");
            ObjectOutputStream saida = new ObjectOutputStream(arquivo);
            
            saida.writeObject(this);
            saida.close();
            
            System.out.println("Dados salvos com sucesso");
            
        }catch(IOException e){
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
        
    }
    
    public static GerenciadorLogistica carregarDados(){
        
        try{
            ObjectInputStream in = new ObjectInputStream
            (new FileInputStream("transbr_dados.dat"));
            
            GerenciadorLogistica gl = (GerenciadorLogistica) in.readObject();
            in.close();
            
            System.out.println("Dados carregados com suceso");
            return gl;
            
        }catch(Exception e){
            System.out.println("Nenhum arquivo encontrado. Criando...");
        }
        
        return new GerenciadorLogistica();
    }

}
