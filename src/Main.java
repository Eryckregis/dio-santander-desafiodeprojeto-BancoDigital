import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        Cliente client = new Cliente();

        System.out.println("Digite seu Nome:");
        client.setNome(scanner.nextLine());

        Conta contaCorrente = new ContaCorrente(client);
        Conta contaPoupanca = new ContaPoupanca(client);

        System.out.printf("Bem-vindo ao DevBank ", client.getNome());
        System.out.println("Deseja entrar em qual conta?");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");

        int opcaoConta = scanner.nextInt();

        Conta contaSelecionada = null;

        switch (opcaoConta) {
            case 1 -> contaSelecionada = contaCorrente;
            case 2 -> contaSelecionada = contaPoupanca;
            default -> {
                System.out.println("Opção inválida!");
                System.exit(0);
            }
        }

        int opcao;
        do {
            System.out.println("\nDigite qual tipo de transação deseja:");
            System.out.println("1 - Sacar");
            System.out.println("2 - Transferir");
            System.out.println("3 - Depositar");
            System.out.println("4 - Imprimir extrato");
            System.out.println("5 - Exibir saldo");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Valor do saque: ");
                    double valor = scanner.nextDouble();
                    contaSelecionada.sacar(valor);
                }
                case 2 -> {
                    System.out.print("Valor da transferência: ");
                    double valor = scanner.nextDouble();
                    contaSelecionada.transferir(valor,
                            contaSelecionada == contaCorrente ? contaPoupanca : contaCorrente);
                }
                case 3 -> {
                    System.out.print("Valor do depósito: ");
                    double valor = scanner.nextDouble();
                    contaSelecionada.depositar(valor);
                }
                case 4 -> contaSelecionada.imprimirExtrato();
                case 5 -> contaSelecionada.exibirSaldo();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
