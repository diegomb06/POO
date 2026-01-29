public class Produto {
    //Atributos
    public String produto;
    public double preco;
    private int estoque;

    //Construtor

    public Produto(String produto,double preco, int estoque){
        this.produto = produto;
        this.preco = preco;
        this.estoque = estoque;
    }

    //setter

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }
    //getter

    public int getEstoque() {
        return estoque;
    }

    //Métodos
    public void vender(){
        if (estoque >0){
            System.out.println("Produto " + produto + " vendido");
            estoque -= 1;
        }
    }
    public void repor(){
        System.out.println("Repondo produto...");
        estoque += 1;
    }
    public String exibirProduto(){
        return "Produto: " + produto +
                "\nPreço: " + preco +
                "\nEstoque: " + estoque;
    }
}
