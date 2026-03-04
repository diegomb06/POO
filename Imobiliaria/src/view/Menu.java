package view;

import controller.ImobiliariaController;
import model.Casa;
import model.Loja;
import model.Predio;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Menu {

    private ImobiliariaController controller;
    private Scanner scanner;

    public Menu(ImobiliariaController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
    }

    public void iniciar() {

        int opcao;

        do {
            System.out.println("\n== IMOBILIÁRIA BRITO ==");
            System.out.println("1 - Adicionar Casa");
            System.out.println("2 - Adicionar Prédio");
            System.out.println("3 - Adicionar Loja");
            System.out.println("4 - Listar Construções");
            System.out.println("5 - Informar Área Total");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    adicionarCasa();
                    break;

                case 2:
                    adicionarPredio();
                    break;

                case 3:
                    adicionarLoja();
                    break;

                case 4:
                    listarConstrucoes();
                    break;

                case 5:
                    System.out.println("Área total: "
                            + controller.areaTotal() + " m²");
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void listarConstrucoes() {

        var lista = controller.listar();

        if (lista.isEmpty()) {
            System.out.println("Nenhuma construção cadastrada.");
        } else {
            for (var c : lista) {
                System.out.println(c.getDescricao());
            }
        }
    }

    private void adicionarCasa() {

        scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = lerDouble();

        System.out.print("Largura: ");
        double largura = lerDouble();

        System.out.print("Comprimento: ");
        double comprimento = lerDouble();

        Casa casa = new Casa(endereco, preco, largura, comprimento);

        controller.adicionar(casa);

        System.out.println("Casa cadastrada com sucesso!");
    }

    private void adicionarPredio() {

        scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = lerDouble();

        System.out.print("Quantidade de andares: ");
        int andares = lerInt();

        System.out.print("Área por andar: ");
        double area = lerDouble();

        Predio predio = new Predio(endereco, preco, andares, area);

        controller.adicionar(predio);

        System.out.println("Prédio cadastrado com sucesso!");
    }

    private void adicionarLoja() {

        scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = lerDouble();

        System.out.print("Largura: ");
        double largura = lerDouble();

        System.out.print("Comprimento: ");
        double comprimento = lerDouble();

        Loja loja = new Loja(endereco, preco, largura, comprimento);

        controller.adicionar(loja);

        System.out.println("Loja cadastrada com sucesso!");
    }
    private double lerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite novamente: ");
            }
        }
    }

    private int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite novamente: ");
            }
        }
    }
}