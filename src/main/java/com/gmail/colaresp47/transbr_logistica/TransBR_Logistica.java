package com.gmail.colaresp47.transbr_logistica;

import java.util.Scanner;
import java.util.ArrayList;

public class TransBR_Logistica {
    
    static Scanner sc = new Scanner(System.in);
    static GerenciadorLogistica gl;
    
    public static void listarMotoristas() {

        ArrayList<Motorista> lista = gl.getListaMotoristas();

        for(int i=0; i<lista.size(); i++) {
            System.out.println(i + " - " + lista.get(i));
        }
    }
    
    public static void listarVeiculos() {
        System.out.println("Modelo: 1 - Caminhao Bau / 2 - Carreta Tanque\n");
        ArrayList<Veiculo> lista = gl.getListaVeiculos();

        for(int i=0; i<lista.size(); i++) {
            System.out.println(i + " - " + lista.get(i));
        }
    }
    
    public static void listarCargas() {
        
        System.out.println("Tipo: 1 - Regular / 2 - Perigosa\n");
        ArrayList<Carga> lista = gl.getListaCargas();

        for(int i=0; i<lista.size(); i++) {
            System.out.println(i + " - " + lista.get(i));
        }
    }
    
    public static int opcao(){
        
        System.out.println("1 - Cadastrar Motorista");
        System.out.println("2 - Cadastrar Veiculo");
        System.out.println("3 - Cadastrar Carga");
        System.out.println("4 - Cadastrar Viagem");
        System.out.println("5 - Listar Viagens");
        System.out.println("6 - Salvar e sair");
        System.out.println("Escolha: ");
        
        return sc.nextInt();
        
    }
    
    public static void cadastrarMotorista(){
        
        System.out.println("--- Cadastrar Motorsita ---");
        sc.nextLine();
        System.out.println("Nome: ");
        String nome = sc.nextLine();
        System.out.println("CNH: ");
        String cnh = sc.nextLine();
        System.out.println("Possui MOPP? (1-Sim / 2-Nao)");
        int resposta = sc.nextInt();
        boolean mopp = (resposta == 1);
        Motorista m = new Motorista(nome, cnh, mopp);
        
        
        try{
            gl.adicionarMotorista(m);
            System.out.println("Motorista cadastrado!\n");
        }catch(DadosRepetidosException e){
            System.out.println("Erro: " + e.getMessage());
        }
        
    }
    
    public static void cadastrarVeiculo(){
        
        System.out.println("--- Cadastrar Veiculo ---");
        System.out.println("Modelo ( 1- Caminhao Bau / 2 - Carreta Tanque): ");
        int modelo = sc.nextInt();
        sc.nextLine();
        System.out.println("Placa: ");
        String placa = sc.nextLine();
        System.out.println("Capacidade maxima (em t): ");
        double pesoMaximo = sc.nextDouble();
        Veiculo veiculo;
        
        if(modelo == 1){
            veiculo = new CaminhaoBau(modelo, placa, pesoMaximo);      
        }else{
            System.out.println("Inspecao ativa (1 - Sim / 2 - Nao)");
            int resposta = sc.nextInt();
            boolean inspecaoAtiva = (resposta == 1);
            veiculo = new CarretaTanque(inspecaoAtiva, modelo, placa, 
                    pesoMaximo);
        }
        
        try{
            gl.adicionarVeiculo(veiculo);
            System.out.println("Veiculo cadastrado!\n");
        }catch(DadosRepetidosException e){
            System.out.println("Erro: " + e.getMessage());
        }
        
        
    }
    
    public static void cadastrarCarga(){
        
        System.out.println("--- Cadastrar Carga ---");
        System.out.println("Tipo (1 - Regular / 2 - Perigosa): ");
        int tipo = sc.nextInt();
        sc.nextLine();
        System.out.println("Peso (em t): ");
        double peso = sc.nextDouble();
        sc.nextLine();
        System.out.println("Preco da carga (em R$): ");
        double valor = sc.nextDouble();
        sc.nextLine();
        Carga carga;
        
        if(tipo == 1){
            carga = new CargaRegular(tipo, peso, valor);
        }else{
            System.out.println("Numero ONU: ");
            String numONU = sc.nextLine();
            System.out.println("Licenca Ambiental (1 - Sim / 2 - Nao): ");
            int resposta = sc.nextInt();
            boolean licencaAmbiental = (resposta == 1);
            carga = new CargaPerigosa(numONU, licencaAmbiental, tipo, peso, valor);
        }
        
        gl.adicionarCarga(carga);
        System.out.println("Carga cadastrada!\n");
    }
    
    public static void cadastrarViagem(){
        
        if(gl.getListaMotoristas().isEmpty()){
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }

        if(gl.getListaVeiculos().isEmpty()){
            System.out.println("Nenhum veiculo cadastrado.");
            return;
        }

        if(gl.getListaCargas().isEmpty()){
            System.out.println("Nenhuma carga cadastrada.");
            return;
        }
        
        System.out.println("--- Cadastrar Viagem ---");
        System.out.println("Motoristas: ");
        listarMotoristas();
        System.out.println("Escolha o motorista: ");
        int m = sc.nextInt();
        
        System.out.println("--- Cadastrar Viagem ---");
        System.out.println("Vieculos: ");
        listarVeiculos();
        System.out.println("Escolha o veiculo: ");
        int v = sc.nextInt();
        
        System.out.println("--- Cadastrar Viagem ---");
        System.out.println("Cargas: ");
        listarCargas();
        System.out.println("Escolha a carga: ");
        int c = sc.nextInt();
        
        Motorista motorista = gl.getListaMotoristas().get(m);
        Veiculo veiculo = gl.getListaVeiculos().get(v);
        Carga carga = gl.getListaCargas().get(c);
        
        try{
            Viagem viagem = new Viagem(motorista, veiculo, carga);
            viagem.autorizar();
            gl.adicionarViagem(viagem);
            System.out.println("Viagem cadastrada!\n");
        }catch(RuntimeException e){
            System.out.println("Erro: " + e.getMessage());
        }
        
    }
    
    public static void listarViagens() {

        ArrayList<Viagem> lista = gl.getListaViagens();

        for(int i=0; i<lista.size(); i++) {
            System.out.println(i + " - " + lista.get(i));
        }
    }
    
    public static void executar(){
        
        int escolha;
        do{
            
            escolha = opcao();
            System.out.println("Opcao escolhida: " + escolha);
            switch(escolha){
                
                case 1:
                    cadastrarMotorista();
                    break;
                    
                case 2:
                    cadastrarVeiculo();
                    break;
                    
                case 3:
                    cadastrarCarga();
                    break;
                    
                case 4:
                    cadastrarViagem();
                    break;
                    
                case 5:
                    System.out.println("--- Listar Viagens ---");
                    listarViagens();
                    System.out.println("Fim da listagem");
                    break;
                    
                case 6:
                    gl.salvarDados();
                    System.out.println("Salvando e encerrando...");
                    break;
                    
                default:
                    System.out.println("Opcao invalida!");
                
            }
            
        }while(escolha!=6);
        
    }

    public static void main(String[] args) {
        
        System.out.println(" === TransBR Logistica ===\n");
        
        gl = GerenciadorLogistica.carregarDados();
        executar();
        
    }
}
