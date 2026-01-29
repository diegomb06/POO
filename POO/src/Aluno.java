public class Aluno {
    //Atributos
    private double nota1;
    private double nota2;
    public String nome;


    //Construtor

    public Aluno(String nome,double nota1,double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
    //Getter
    public double getNota1() {
        return nota1;
    }
    public double getNota2() {
        return nota2;
    }

    //Métodos
    public void calcularMedia(){
        double media = (nota1 + nota2)/2;
        System.out.println("Média do aluno: " + media);
    }
    public void verificarSituacao(){
        double media = (nota1 + nota2)/2;
        if(media >=7){
            System.out.println("Aluno: " + nome + "\nSituação: APROVADO");
        }else if (media > 4 && media <7){
            System.out.println("Aluno: " + nome + "\nSituação: RECUPERAÇÃO");
        }else{
            System.out.println("Aluno: " + nome + "\nSituação: REPROVADO");
        }
    }
}
