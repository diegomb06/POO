package service;

import model.Construcao;
import repository.ConstrucaoRepository;
import java.util.List;

public class ImobiliariaService {

    private ConstrucaoRepository repository;

    public ImobiliariaService(ConstrucaoRepository repository) {
        this.repository = repository;
    }

    public void cadastrarConstrucao(Construcao construcao) {
        repository.salvar(construcao);
    }

    public void excluirConstrucao(Construcao construcao) {
        repository.remover(construcao);
    }

    public List<Construcao> listarConstrucoes() {
        return repository.listar();
    }

    public double calcularAreaTotal() {
        double total = 0;

        for (Construcao c : repository.listar()) {
            total += c.calcularArea();
        }

        return total;
    }
}
