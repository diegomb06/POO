package controller;
import java.util.ArrayList;
public class Imobiliaria {
    private ArrayList<Construcao> catalogo;

    public Imobiliaria() {
        catalogo = new ArrayList<>();
    }

    public void adicionarConstrucao(Construcao construcao) {
        catalogo.add(construcao);
    }

    public void removerConstrucao(Construcao construcao) {
        catalogo.remove(construcao);
    }

    public void listarConstrucoes() {
        if (catalogo.isEmpty()) {
            System.out.println("Nenhuma construção cadastrada.");
        } else {
            for (Construcao c : catalogo) {
                System.out.println(c.getDescricao());
            }
        }
    }

    public double informarArea() {
        double total = 0;
        for (Construcao c : catalogo) {
            total += c.calcularArea();
        }
        return total;
    }
}
