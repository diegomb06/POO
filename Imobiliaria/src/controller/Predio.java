package controller;

public class Predio extends Imovel{
    //Atributos
    private int andares;
    private double areaPorAndar;

    //Construtor

    public Predio(int andares, int aptPorAndar) {
        this.andares = andares;
        this.areaPorAndar = areaPorAndar;
    }

    public Predio(String endereco, double preco, int andares, int areaPorAndar) {
        super(endereco, preco);
        this.andares = andares;
        this.areaPorAndar = areaPorAndar;
    }
    @Override
    public double calcularArea(){
        return andares * areaPorAndar;
    }
    public String getDescricao(){
        return"Descrição com informações do Prédio: " +
                "\nEndereço: " + super.getEndereco() +
                "\nPreço: R$ " + super.getPreco() +
                "\nQuantidade de andares: " + andares +
                "\nÁrea: " + calcularArea()+
                "=============================";
    }


}
