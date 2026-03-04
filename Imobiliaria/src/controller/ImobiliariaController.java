package controller;
import model.Construcao;
import service.ImobiliariaService;
import java.util.List;

public class ImobiliariaController {
    private ImobiliariaService service;

    public ImobiliariaController(ImobiliariaService service) {
        this.service = service;
    }

    public void adicionar(Construcao construcao) {
        service.cadastrarConstrucao(construcao);
    }

    public void remover(Construcao construcao) {
        service.excluirConstrucao(construcao);
    }

    public List<Construcao> listar() {
        return service.listarConstrucoes();
    }

    public double areaTotal() {
        return service.calcularAreaTotal();
    }
}
