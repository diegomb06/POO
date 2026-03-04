package repository;
import model.Construcao;
import java.util.ArrayList;
import java.util.List;

public class ConstrucaoRepository {
    private List<Construcao> catalogo;

    public ConstrucaoRepository() {
        this.catalogo = new ArrayList<>();
    }

    public void salvar(Construcao construcao) {
        catalogo.add(construcao);
    }

    public void remover(Construcao construcao) {
        catalogo.remove(construcao);
    }

    public List<Construcao> listar() {
        return catalogo;
    }

    public boolean estaVazio() {
        return catalogo.isEmpty();
    }
}
