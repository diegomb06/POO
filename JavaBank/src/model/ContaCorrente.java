package model;

public class ContaCorrente extends Conta implements Tarifavel{


    //Construtor
    public ContaCorrente(String nome, double saldoDisponivel, String tipoConta) {
        super(nome, saldoDisponivel, tipoConta);
    }
    //Métodos
    public boolean aplicar(double valor,Conta destino){
        if (destino == null){
            return false;
        }
        if (valor <= 0){
            return false;
        }

        boolean saqueRealizado = this.sacar(valor);
        if (saqueRealizado){
            destino.depositar(valor);
            return true;
        }
        return true;
    }
    @Override
    public boolean sacar(double valor){
         if (valor <=0){
             return false;
         }
         if (valor > getSaldoDisponivel()){
             return false;
         }
         saldoDisponivel -= valor;
         return true;
    }

    @Override
    public void aplicarTarifaMensal(double valor) {
        if (saldoDisponivel >= valor){
            saldoDisponivel -= valor;
            System.out.println("O valor de: " + valor + " foi descontado da sua conta");
        }
        if (saldoDisponivel < valor){
            System.out.println("Não será cobrado a tarifa mensal.");

        }

    }

    @Override
    public void cobrarTaxa(double valor) {

    }

}
