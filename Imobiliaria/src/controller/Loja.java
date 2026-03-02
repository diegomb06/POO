package controller;

public class Loja extends Imovel{
    //Atributos
    private double altura;
    private double comprimento;
    //Construtor
    public Loja(double altura, double comprimento) {
        this.altura = altura;
        this.comprimento = comprimento;
    }

    public Loja(String endereco, double preco, double altura, double comprimento) {
        super(endereco, preco);
        this.altura = altura;
        this.comprimento = comprimento;
    }
    //Getters
    public double getAltura() {
        return altura;
    }

    public double getComprimento() {
        return comprimento;
    }

    @Override
    public double calcularArea(){
        return altura * comprimento;
    }
    public String getDescricao(){
        return "Descrição com as informações da loja:" +
                "\nEndereço: " + getEndereco() +
                "\nPreço: R$ " + getPreco() +
                "\nAltura: " + getAltura() +
                "\nComprimento: " + getComprimento() +
                "\nÁrea: " + calcularArea() + "  m2"+
                "=============================";
    }
}
