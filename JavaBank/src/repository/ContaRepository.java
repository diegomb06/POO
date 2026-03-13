package repository;
import model.Conta;
import java.util.ArrayList;
import java.util.List;

public class ContaRepository {
        private List <Conta> contas;
        //Métodos
        public ContaRepository(){
            this.contas = new ArrayList<>();
        }
        public void salvar(Conta conta){
            contas.add(conta);
        }
        public List<Conta> listar(){
            return contas;
        }
}
