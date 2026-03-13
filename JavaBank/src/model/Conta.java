package model;

import java.util.Random;

public abstract class Conta {

    // Atributos

    private int numeroConta;
    private String nome;
    protected double saldoDisponivel =0;  // protected para subclasses acessarem
    private String tipoConta;

    // Construtor
    public Conta(String nome,  double saldoDisponivel, String tipoConta) {
        this.nome = nome;
        this.saldoDisponivel = saldoDisponivel;
        this.tipoConta = tipoConta;
    }

    // Getters
    public String getNome() {
        return nome;
    }



    public double getSaldoDisponivel() {
        return saldoDisponivel;
    }
    public String getTipoConta() {
        return tipoConta;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    // Métodos
    private int gerarNumeroConta(){
        Random random = new Random();
        return  random.nextInt(90000) + 10000;
    }
    public int getNumeroConta() {
        return numeroConta;
    } // Getter do método numero conta

    public void depositar(double valor) {
        if (valor > 0) {
            saldoDisponivel += valor;
        }
    }

    // Cada tipo de conta define sua regra de saque
    public abstract boolean sacar(double valor);



    @Override
    public String toString() {
        return "--- Java Bank ---" +
                "\nTitular: " + nome +
                "\nNúmero da Conta: " + numeroConta +
                "\nSaldo: R$ " + saldoDisponivel +
                "\nTipo de Conta: " + tipoConta +
                "\n------------------";
    }
}