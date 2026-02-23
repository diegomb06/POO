package Aplicacao;

import Modelo.ItemGeral;
import Modelo.Livro;
import Modelo.Musica;
import Modelo.Revista;
import Servico.ItemServico;
import Repositorio.ItensRepositorio;
import java.util.*;
import java.util.Scanner;
public class Main{
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        ItensRepositorio repositorio = new ItensRepositorio();
        ItemServico servico = new ItemServico(repositorio);


        String menu = """
                Bem-vindo(a) a BPV sua Biblioteca Pessoal Virtual.
                
                O que deseja fazer?
                1.Registrar um novo item
                2.Consultar itens
                3.Listar por categoria
                4.Remover itens por título
                5.Sair
                """;

        while (true) {
            System.out.println(menu);
            int resposta = scan.nextInt();
            scan.nextLine();

            switch (resposta) {

                case 1 -> {
                    System.out.print("Categoria (Livro, Musica, Revista): ");
                    String categoria = scan.nextLine();
                    // VALIDAÇÃO PARA NÃO FICAR COM O CAMPO VAZIO
                    if (categoria.trim().isEmpty()) {
                        System.out.println("Categoria obrigatória!");
                        break;
                    }

                    System.out.print("Título: ");
                    String titulo = scan.nextLine();
                    if (titulo.trim().isEmpty()){
                        System.out.println("O campo título deve ser preenchido com o nome do item.");
                        break;
                    }

                    System.out.print("Autor: ");
                    String autor = scan.nextLine();
                    if (autor.trim().isEmpty()){
                        System.out.println("O campo autor deve ser preenchido com o nome do autor/artista do item.");
                    }

                    System.out.print("Quantidade: ");
                    String qtdEntrada = scan.nextLine();
                    int quantidade;

                    try {
                        quantidade = Integer.parseInt(qtdEntrada);
                    } catch (NumberFormatException e) {
                        System.out.println("Quantidade inválida!");
                        break;
                    }

                    System.out.print("Ano de publicação: ");
                    String anoEntrada = scan.nextLine();
                    int ano;

                    try {
                        ano = Integer.parseInt(anoEntrada);
                    } catch (NumberFormatException e) {
                        System.out.println("Ano inválido!");
                        break;
                    }

                    ItemGeral item = null;

                    //COM BASE EM CATEGORIA ELE DIZ SE É LIVRO, REVISTA OU MÚSICA E PEDE OS ATRIBUTOS ESPECIFICOS DAS CLASSES
                    if (categoria.equalsIgnoreCase("Livro")) {

                        System.out.print("Editora: ");
                        String editora = scan.nextLine();

                        item = new Livro(titulo, categoria, autor, quantidade, ano, editora);

                    } else if (categoria.equalsIgnoreCase("Musica")) { // MESMA COISA AQUI

                        System.out.print("Gênero musical: ");
                        String genero = scan.nextLine();

                        System.out.print("Duração (em segundos): ");
                        int duracao = Integer.parseInt(scan.nextLine());

                        item = new Musica(titulo, categoria, autor, quantidade, ano, genero, duracao);

                    } else if (categoria.equalsIgnoreCase("Revista")) {

                        System.out.print("Mês de edição: ");
                        String mes = scan.nextLine();

                        item = new Revista(titulo, categoria, autor, quantidade, ano, categoria, mes);

                    } else {
                        System.out.println("Categoria inválida!");//VALIDAÇÃOZINHA PARA CASO A CATEGORIA FOR INVÁLIDA
                        break;
                    }

                    servico.adicionar(item);
                    System.out.println("Item registrado com sucesso!");
                }

                case 2 -> {
                    List<ItemGeral> todos = servico.listarTodos();
                    for (ItemGeral item : todos) {
                        System.out.println(item.toString());
                        System.out.println("----------------------------");
                    }
                }

                case 3 -> {
                    System.out.print("Categoria: ");
                    String cat = scan.nextLine();

                    List<ItemGeral> filtrados = servico.listarPorCategoria(cat);
                    for (ItemGeral item : filtrados) {
                        System.out.println(item.toString());
                        System.out.println("----------------------------");
                    }
                }

                case 4 -> {
                    System.out.print("Título do item: ");
                    String titulo = scan.nextLine();

                    if (servico.remover(titulo)) {
                        System.out.println("Item removido");
                    } else {
                        System.out.println("Item não encontrado");
                    }
                }

                case 5 -> {
                    System.out.println("Você escolheu sair");
                    return; // FINALIZA O PROGRAMA
                }

                default -> System.out.println("Opção inválida.");
            }
        }



    }
}
