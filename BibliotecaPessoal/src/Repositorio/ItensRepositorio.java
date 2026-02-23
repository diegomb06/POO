package Repositorio;


import Modelo.ItemGeral;
import java.util.ArrayList;
import java.util.List;

    public class ItensRepositorio {

        private List<ItemGeral> itens;

        public ItensRepositorio() {
            itens = new ArrayList<>();
        }

        // Adicionar item
        public void adicionar(ItemGeral item) {
            itens.add(item);
        }

        // Listar todos
        public List<ItemGeral> listarTodos() {
            return itens;
        }

        // Listar por categoria
        public List<ItemGeral> listarPorCategoria(String categoria) {
            List<ItemGeral> filtrados = new ArrayList<>();

            for (ItemGeral item : itens) {
                if (item.getCategoria().equalsIgnoreCase(categoria)) {
                    filtrados.add(item);
                }
            }

            return filtrados;
        }

        // Remover por título
        public boolean removerPorTitulo(String titulo) {
            for (ItemGeral item : itens) {
                if (item.getNome().equalsIgnoreCase(titulo)) {
                    itens.remove(item);
                    return true;
                }
            }
            return false;
        }
    }

