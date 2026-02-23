package Modelo;

public class Livro extends ItemGeral{
    //Atributos
    private int numeroPaginas;
    private String editora;

    //Construtor

    public Livro(String nome, String categoria, String autor, int quantidadeEstoque, int anoPublicacao, String editora) {
        super(nome,categoria, autor, quantidadeEstoque, anoPublicacao);
        this.editora = editora;
        this.numeroPaginas = numeroPaginas;
    }
    //Getter

    public String getEditora() {
        return editora;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }
    //Setter


    public void setEditora(String editora) {
        this.editora = editora;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public String toString(){

        return  super.toString() +
                "\nEditora: " + getEditora() +
                "\nNumero de páginas: " + getNumeroPaginas();
    }

}
