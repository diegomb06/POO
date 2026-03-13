package service;

import model.Conta;
import repository.ContaRepository;
import java.util.List;

public class ContaService {
    private ContaRepository repository;

    public ContaService(ContaRepository repository){
        this.repository = repository;
    }
    public void salvarConta (Conta conta ){
        repository.salvar(conta);
    }

    public List<Conta> listarContas(){
        return repository.listar();
    }

}
