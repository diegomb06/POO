package controller;

public abstract class Imovel implements Construcao {
    //Atributos
    private String endereco;
    private double preco;

    //Construtor
    public Imovel(){}

    public Imovel(String endereco, double preco) {
        this.endereco = endereco;
        this.preco = preco;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getPreco() {
        return preco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public abstract double calcularArea();
    public abstract String getDescricao();
}
