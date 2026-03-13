package view;
import controller.ContaController;
import model.ContaCorrente;
import model.Conta;
import model.ContaPoupanca;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Menu {
    private Scanner scan;
    private ContaController controller;

    public Menu(ContaController controller){
        this.controller = controller;
        this.scan = new Scanner(System.in);
        scan.useLocale(Locale.US);
    }
    public void iniciar() {
        int opcao;

        while(true) {
            System.out.println("""
                --Java Bank--
                
                Seja bem vindo ao seu banco digital Java! O que deseja fazer hoje?
                
                1 - Criar conta corrente.
                2 - Criar conta poupança.
                3 - Depositar.
                4 - Sacar.
                5 - Exibir dados da Conta.
                6 - Sair.
                
                """);

            opcao = scan.nextInt();
            scan.nextLine(); // ← LIMPAR O BUFFER APÓS nextInt() - ESSENCIAL!

            switch (opcao) {
                case 1:
                    System.out.println("Nome do titular: ");
                    String nome = scan.nextLine(); // Agora funciona corretamente

                    ContaCorrente contaC = new ContaCorrente(nome, 0, "Corrente");
                    controller.adicionar(contaC);
                    System.out.println("Conta corrente criada com sucesso para " + nome + "!");
                    break;

                case 2:
                    System.out.println("Nome do titular: ");
                    String nomeT = scan.nextLine(); // Agora funciona corretamente

                    ContaPoupanca contaP = new ContaPoupanca(nomeT, 0, "Poupança");
                    controller.adicionar(contaP);
                    System.out.println("Conta poupança criada com sucesso para " + nomeT + "!");
                    break;

                case 3:
                    if (controller.getContas().isEmpty()) {
                        System.out.println("Nenhuma conta cadastrada!");
                        break;
                    }

                    System.out.println("Digite o nome do titular para depósito: ");
                    String titular = scan.nextLine(); // Agora funciona

                    Conta conta = controller.buscarContaPorTitular(titular);

                    if (conta != null) {
                        System.out.println("Digite o valor para depositar: ");
                        double valor = scan.nextDouble();
                        scan.nextLine(); // ← Limpar buffer após nextDouble()

                        conta.depositar(valor);
                        System.out.println("Depósito realizado com sucesso! Novo saldo: R$" + conta.getSaldoDisponivel());
                    } else {
                        System.out.println("Conta não encontrada!");
                    }
                    break;

                case 4:
                    if (controller.getContas().isEmpty()) {
                        System.out.println("Nenhuma conta cadastrada!");
                        break;
                    }

                    System.out.println("Digite o nome do titular para saque: ");
                    String t = scan.nextLine(); // Agora funciona

                    Conta conta1 = controller.buscarContaPorTitular(t);

                    if (conta1 != null) {
                        System.out.println("Digite o valor para sacar: ");
                        double valor = scan.nextDouble();
                        scan.nextLine(); // ← Limpar buffer após nextDouble()

                        if (conta1.sacar(valor)) {
                            System.out.println("Saque realizado com sucesso! Novo saldo: R$" + conta1.getSaldoDisponivel());
                        } else {
                            System.out.println("Saldo insuficiente! Saldo atual: R$" + conta1.getSaldoDisponivel());
                        }
                    } else {
                        System.out.println("Conta não encontrada");
                    }
                    break;

                case 5:
                    System.out.println("=== DADOS DAS CONTAS ===");
                    List<Conta> contas = controller.getContas();

                    if (contas.isEmpty()) {
                        System.out.println("Nenhuma conta cadastrada!");
                    } else {
                        for (int i = 0; i < contas.size(); i++) {
                            Conta c = contas.get(i);
                            System.out.println("Conta " + (i + 1) + ":");
                            System.out.println("  Titular: " + c.getNome());
                            System.out.println("  Tipo: " + c.getTipoConta());
                            System.out.println("  Saldo: R$" + c.getSaldoDisponivel());
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Saindo do sistema...");
                    return;

                default:
                    System.out.println("Opção inválida! Digite um número entre 1 e 6.");
            }

            // Pequena pausa para o usuário ler as mensagens
            System.out.println("Pressione Enter para continuar...");
            scan.nextLine(); // Aguarda o usuário pressionar Enter
        }
    }


}

