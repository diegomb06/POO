public class Pessoa {
    //Atributos
    public String nome;
    public int idade;


    //Métodos
    public String exibirDados(){
        return "Nome: " + nome +
                "\nIdade: " + idade;
    }
    public void fazerAniversario(){
        idade += 1;
        System.out.println("Você completou ano! Parabéns! pelos " + idade + " anos!");
    }



    //Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
