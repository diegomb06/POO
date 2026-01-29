public class Conta {
    //Atributos
    private String titular;
    protected double saldo = 0;
    private int conta;
    private int agencia;

    //Construtor

    public Conta(String titular, int conta, int agencia) {
        this.titular = titular;

        this.conta = conta;
        this.agencia = agencia;
    }
    public Conta(){

    }

    //Getters

    public int getAgencia() {
        return agencia;
    }

    public int getConta() {
        return conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    //Setter

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setConta(int conta) {
        this.conta = conta;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Metodos

    public void depositar(double valor){
        saldo += valor;
        System.out.println("Deposito concluído com sucesso.");
    }
    public void sacar (double valor){
        if (valor <=0){
            System.out.println("Impossível realizar o saque.");
        }
        saldo -= valor;
        System.out.println("Saque realizado com sucesso!");
    }
    public void transferir(double valor, Conta destino){
        if(saldo > 0){
            saldo-= valor;
            destino.depositar(valor);
        }else {
            System.out.println("Saldo insuficiente");
        }
    }
    public String exibirConta(){
        return "Titular: " + titular +
                "\nConta: " + conta +
                "\nAgência: " + agencia +
                "\nSaldo: " + saldo;
    }

}
