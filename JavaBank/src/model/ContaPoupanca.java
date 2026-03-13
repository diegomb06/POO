package model;

public class ContaPoupanca extends Conta{
    //Construtor
    public ContaPoupanca(String nome,  double saldoDisponivel,String tipoConta) {
        super(nome, saldoDisponivel, tipoConta);
    }
    //Métodos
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
    public boolean resgatar(double valor, Conta destino){
        if (destino == null) {
            return false;
        }

        if (valor <= 0) {
            return false;
        }

        // tenta sacar da poupança
        boolean saqueRealizado = this.sacar(valor);

        if (saqueRealizado) {
            destino.depositar(valor);
            return true;
        }

        return false;

    }

}
