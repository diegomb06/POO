package aplication;

import controller.ImobiliariaController;
import repository.ConstrucaoRepository;
import service.ImobiliariaService;
import view.Menu;

public class Main {

    public static void main(String[] args) {

        ConstrucaoRepository repository = new ConstrucaoRepository();
        ImobiliariaService service = new ImobiliariaService(repository);
        ImobiliariaController controller = new ImobiliariaController(service);

        Menu menu = new Menu(controller);
        menu.iniciar();
    }
}