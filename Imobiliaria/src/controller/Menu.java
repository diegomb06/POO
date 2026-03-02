package controller;
import java.util.Scanner;
import java.util.Locale;
public class Menu {
    private Imobiliaria imobiliaria;
    private Scanner scanner;

    public Menu() {
        imobiliaria = new Imobiliaria();
        scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
    }

    public void iniciar() {

        int opcao;

        do {
            System.out.println("\n===== MENU IMOBILIÁRIA =====");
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
                    imobiliaria.listarConstrucoes();
                    break;

                case 5:
                    System.out.println("Área total: " +
                            imobiliaria.informarArea() + " m²");
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void adicionarCasa() {
        scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();

        System.out.print("Largura: ");
        double largura = scanner.nextDouble();

        System.out.print("Comprimento: ");
        double comprimento = scanner.nextDouble();

        Casa casa = new Casa(endereco, preco, largura, comprimento);
        imobiliaria.adicionarConstrucao(casa);
    }

    private void adicionarPredio() {
        scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();

        System.out.print("Quantidade de andares: ");
        int andares = scanner.nextInt();

        System.out.print("Área por andar: ");
        int area = scanner.nextInt();

        Predio predio = new Predio(endereco, preco, andares, area);
        imobiliaria.adicionarConstrucao(predio);
    }

    private void adicionarLoja() {
        scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();

        System.out.print("Largura: ");
        double largura = scanner.nextDouble();

        System.out.print("Comprimento: ");
        double comprimento = scanner.nextDouble();

        Loja loja = new Loja(endereco, preco, largura, comprimento);
        imobiliaria.adicionarConstrucao(loja);
    }
}
