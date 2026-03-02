package controller;

public class Casa extends Imovel{
    //Atributos
    private double largura;
    private double altura;
    public Casa() {
    }
    //Construtor
    public Casa(String endereco, double preco, double largura, double altura) {
        super(endereco, preco);
        this.largura = largura;
        this.altura = altura;
    }
    //Getters
    public double getAltura() {
        return altura;
    }

    public double getLargura() {
        return largura;
    }

    @Override
    public double calcularArea() {

        return largura * altura;
    }

    @Override
    public String getDescricao() {
        return  "Descrição com informações da Casa:" +
                "\nEndereço: " + super.getEndereco() +
                "\nPreço: " + super.getPreco() +
                "\nLargura: " + getLargura() +
                "\nAltura: " + getAltura() +
                "\nÁrea: " + calcularArea() +
                "=============================";
    }
}
