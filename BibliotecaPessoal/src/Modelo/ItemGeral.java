package Modelo;

public class ItemGeral {
    //Atributos
    private int id;
    private String autor;
    private int anoPublicacao;
    private String nome;

    private String categoria;
    private int quantidadeEstoque;

    //Construtor


    public ItemGeral(String nome,String categoria, String autor, int quantidadeEstoque, int anoPublicacao) {
        this.nome = nome;
        this.categoria = categoria;
        this.autor = autor;
        this.quantidadeEstoque = quantidadeEstoque;
        this.anoPublicacao = anoPublicacao;
    }

    //Getters
    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public String getAutor() {
        return autor;
    }

    public int getId() {
        return id;
    }

    public int getQuantidade() {
        return quantidadeEstoque;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    //Setters
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setQuantidade(int quantidade) {
        this.quantidadeEstoque = quantidade;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    //Métodos
    public void exibirInformacao(){
        System.out.println("Nome: " + nome +  "\nAutor: " + autor +"\nQuantidade: "  + quantidadeEstoque);
    }
    public void validar(){
        if (nome == null || autor == null){
            System.out.println("Cadastro de item não autorizado. Por favor digite todas as informações solicitadas.");

        }
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() +
                "\nCategoria: " + getCategoria() +
                "\nAutor: " + getAutor() +
                "\nQuantidade: " + getQuantidade() +
                "\nAno de publicação: " + getAnoPublicacao();

    }
}
