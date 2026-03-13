package controller;
import model.Conta;
import service.ContaService;
import java.util.List;

public class ContaController {
    private ContaService service;
    private List<Conta> contas;  // Este atributo pode ser removido se não for usado

    public ContaController(ContaService service) {
        this.service = service;
        // Não precisa inicializar this.contas se não for usar
    }

    // Corrigir o getContas() para retornar a lista do service
    public List<Conta> getContas() {
        return service.listarContas();  // Retorna a lista do service, não a local
    }

    public void adicionar(Conta conta) {
        service.salvarConta(conta);
    }

    public List<Conta> listar() {
        return service.listarContas();
    }

    public Conta buscarContaPorTitular(String nome) {
        // Usar a lista do service em vez da lista local
        for (Conta conta : service.listarContas()) {
            if (conta.getNome().equalsIgnoreCase(nome)) {
                return conta;
            }
        }
        return null;
    }
}
