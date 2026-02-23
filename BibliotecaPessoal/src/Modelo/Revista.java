package Modelo;

public class Revista  extends ItemGeral{
    //Atributos
    private String edicao;
    private String mesPublicacao;

    //Construtor

    public Revista(String nome, String categoria, String autor, int quantidadeEstoque, int anoPublicacao, String edicao, String mesPublicacao) {
        super(nome, categoria, autor, quantidadeEstoque, anoPublicacao);
        this.edicao = edicao;
        this.mesPublicacao = mesPublicacao;
    }
    //Getter

    public String getEdicao() {
        return edicao;
    }

    public String getMesPublicacao() {
        return mesPublicacao;
    }
    //Setter

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }

    public void setMesPublicacao(String mesPublicacao) {
        this.mesPublicacao = mesPublicacao;
    }

    @Override
    public String toString(){

        return  super.toString() +
                "\nEdição: " + getEdicao() +
                "\nMês de publicação: " + getMesPublicacao();
    }
}
