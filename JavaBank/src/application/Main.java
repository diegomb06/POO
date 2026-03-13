package application;

import controller.ContaController;
import model.ContaCorrente;
import model.ContaPoupanca;
import repository.ContaRepository;
import service.ContaService;
import view.Menu;
public class Main {

    public static void main (String[] args){
        ContaRepository repository = new ContaRepository();
        ContaService service = new ContaService(repository);
        ContaController controller = new ContaController(service);
      Menu menu = new Menu(controller);
      menu.iniciar();
    }
}