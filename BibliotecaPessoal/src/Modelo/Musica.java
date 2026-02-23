package Modelo;

public class Musica  extends ItemGeral{
    //Atributos
    private String generoMusical;
    private int quantidadeFaixas;

    //Construtor

    public Musica(String nome,String categoria, String autor, int quantidadeEstoque, int anoPublicacao, String generoMusical, int quantidadeFaixas) {
        super(nome,categoria, autor, quantidadeEstoque, anoPublicacao);
        this.generoMusical = generoMusical;
        this.quantidadeFaixas = quantidadeFaixas;
    }
    //Getter

    public String getGeneroMusical() {
        return generoMusical;
    }

    public int getQuantidadeFaixas() {
        return quantidadeFaixas;
    }
    //Setter

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public void setQuantidadeFaixas(int quantidadeFaixas) {
        this.quantidadeFaixas = quantidadeFaixas;
    }

    @Override
    public String toString(){

        return      super.toString() +
                "\nGênero Musical: " + getGeneroMusical() +
                "\nQuantidade de Faixas: " + getQuantidade();
    }

}
