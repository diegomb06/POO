package Servico;

import Modelo.ItemGeral;
import Repositorio.ItensRepositorio;

import java.util.List;

public class ItemServico {
    private ItensRepositorio repositorio;

    public ItemServico(ItensRepositorio repositorio) {
        this.repositorio = repositorio;
    }
    public void adicionar(ItemGeral item) {
        repositorio.adicionar(item);
    }

    public List<ItemGeral> listarTodos() {
        return repositorio.listarTodos();
    }

    public List<ItemGeral> listarPorCategoria(String categoria) {
        return repositorio.listarPorCategoria(categoria);
    }

    public boolean remover(String titulo) {
        return repositorio.removerPorTitulo(titulo);
    }
}
