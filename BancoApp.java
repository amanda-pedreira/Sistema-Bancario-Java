package banco;

import java.util.Scanner;

public class BancoMain {

    static int limite = 100;

    static int[] conta = new int[limite];
    static String[] nome = new String[limite];
    static String[] senhaConta = new String[limite];
    static double[] saldo = new double[limite];
    static String[] historico = new String[limite];
    static int[] qtdSaques = new int[limite];

    static int totalContas = 0;
    static int contaAtual = -1;

    static Scanner input = new Scanner(System.in);

    static {
        conta[0] = 1111;
        nome[0] = "Mariazinha";
        senhaConta[0] = "123";
        saldo[0] = 500;
        historico[0] = "Conta criada com saldo inicial de R$ 500\n";

        conta[1] = 2222;
        nome[1] = "Joaozinho";
        senhaConta[1] = "456";
        saldo[1] = 1000;
        historico[1] = "Conta criada com saldo inicial de R$ 1000\n";

        conta[2] = 3333;
        nome[2] = "Aninha";
        senhaConta[2] = "789";
        saldo[2] = 1500;
        historico[2] = "Conta criada com saldo inicial de R$ 1500\n";

        totalContas = 3;
    }

    public static void main(String[] args) {

        int escolha = 0;

        while (escolha != 9) {
            System.out.println("\n=== MENU DO BANCO ===");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Login");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Ver saldo");
            System.out.println("7 - Extrato");
            System.out.println("8 - Relatório geral");
            System.out.println("9 - Sair");
            System.out.print("Opção: ");

            escolha = Integer.parseInt(input.nextLine());

            if (escolha == 1) {
                criarConta();
            } else if (escolha == 2) {
                fazerLogin();
            } else if (escolha == 3) {
                depositar();
            } else if (escolha == 4) {
                sacar();
            } else if (escolha == 5) {
                transferir();
            } else if (escolha == 6) {
                verSaldo();
            } else if (escolha == 7) {
                verExtrato();
            } else if (escolha == 8) {
                mostrarRelatorio();
            } else if (escolha == 9) {
                System.out.println("Encerrando o sistema...");
            } else {
                System.out.println("Opção inválida!");
            }
        }
    }

    static void criarConta() {

        if (totalContas >= limite) {
            System.out.println("Não é possível criar mais contas.");
            return;
        }

        System.out.print("Número da conta: ");
        conta[totalContas] = Integer.parseInt(input.nextLine());

        System.out.print("Nome do titular: ");
        nome[totalContas] = input.nextLine();

        System.out.print("Senha: ");
        senhaConta[totalContas] = input.nextLine();

        System.out.print("Saldo inicial: ");
        saldo[totalContas] = Double.parseDouble(input.nextLine());

        historico[totalContas] = "Conta criada com saldo de R$ " + saldo[totalContas] + "\n";
        qtdSaques[totalContas] = 0;

        totalContas++;

        System.out.println("Conta criada com sucesso!");
    }

    static void fazerLogin() {
        System.out.print("Número da conta: ");
        int num = Integer.parseInt(input.nextLine());

        System.out.print("Senha: ");
        String s = input.nextLine();

        contaAtual = -1;

        for (int i = 0; i < totalContas; i++) {
            if (conta[i] == num) {
                contaAtual = i;
            }
        }

        if (contaAtual == -1) {
            System.out.println("Conta não encontrada.");
            return;
        }

        if (!senhaConta[contaAtual].equals(s)) {
            System.out.println("Senha incorreta.");
            contaAtual = -1;
            return;
        }

        System.out.println("Login realizado com sucesso!");
    }

    static void depositar() {
        if (contaAtual == -1) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("Valor do depósito: ");
        double v = Double.parseDouble(input.nextLine());

        saldo[contaAtual] += v;
        historico[contaAtual] += "Depósito de R$ " + v + "\n";

        System.out.println("Depósito feito!");
    }

    static void sacar() {
        if (contaAtual == -1) {
            System.out.println("Faça login primeiro.");
            return;
        }

        if (qtdSaques[contaAtual] >= 3) {
            System.out.println("Limite de saques diário atingido.");
            return;
        }

        System.out.print("Valor do saque: ");
        double v = Double.parseDouble(input.nextLine());

        if (v > saldo[contaAtual]) {
            System.out.println("Saldo insuficiente.");
            return;
        }

        saldo[contaAtual] -= v;
        qtdSaques[contaAtual]++;
        historico[contaAtual] += "Saque de R$ " + v + "\n";

        System.out.println("Saque realizado!");
    }

    static void transferir() {
        if (contaAtual == -1) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.print("Conta destino: ");
        int destino = Integer.parseInt(input.nextLine());

        int posDestino = -1;

        for (int i = 0; i < totalContas; i++) {
            if (conta[i] == destino) {
                posDestino = i;
            }
        }

        if (posDestino == -1) {
            System.out.println("Conta destino não existe.");
            return;
        }

        System.out.print("Valor da transferência: ");
        double v = Double.parseDouble(input.nextLine());

        if (v > saldo[contaAtual]) {
            System.out.println("Saldo insuficiente.");
            return;
        }

        saldo[contaAtual] -= v;
        saldo[posDestino] += v;

        historico[contaAtual] += "Transferência de R$ " + v + " para conta " + destino + "\n";
        historico[posDestino] += "Recebido R$ " + v + " da conta " + conta[contaAtual] + "\n";

        System.out.println("Transferência realizada!");
    }

    static void verSaldo() {
        if (contaAtual == -1) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.println("Conta: " + conta[contaAtual]);
        System.out.println("Titular: " + nome[contaAtual]);
        System.out.println("Saldo: R$ " + saldo[contaAtual]);
    }

    static void verExtrato() {
        if (contaAtual == -1) {
            System.out.println("Faça login primeiro.");
            return;
        }

        System.out.println("\n=== EXTRATO ===");
        System.out.println(historico[contaAtual]);
        System.out.println("Saldo atual: R$ " + saldo[contaAtual]);
    }

    static void mostrarRelatorio() {
        System.out.println("\n=== RELATÓRIO GERAL ===");

        for (int i = 0; i < totalContas; i++) {
            System.out.println("Conta: " + conta[i]);
            System.out.println("Titular: " + nome[i]);
            System.out.println("Saldo: R$ " + saldo[i]);
            System.out.println("-------------------");
        }
    }
}
