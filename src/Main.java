import entities.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conta conta = null;
        Cliente cliente = null;
        Cliente cliente1 = new Cliente("Roberto", "13589", "123");
        cliente1.adicionarConta(new Poupança(cliente1));
        boolean aux = true;

        Banco banco = new Banco("Banco imobiliario");
        System.out.println(" ======== " + banco.getNome() + " CRIADO ========");

        System.out.println("Deseja criar uma conta?");
        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase("sim")) {
            System.out.println("Seja bem-vindo");
            System.out.println("Insira seu nome: ");
            String nome = sc.nextLine();

            System.out.println("Insira seu CPF: ");
            String cpf = sc.nextLine();

            System.out.println("Insira sua senha: ");
            String senha = sc.nextLine();
            cliente = new Cliente(nome, cpf, senha);

            System.out.println("Selecione a opção de conta: ");
            System.out.println("1 - Corrente");
            System.out.println("2 - Poupança");
            int input = sc.nextInt();
            sc.nextLine();

            if (!banco.getClienteMap().containsKey(cpf)) {
                if (input == 1) {
                    conta = new Corrente(cliente);
                    System.out.println("Conta corrente criada!");
                    cliente.adicionarConta(conta);
                    banco.getClienteMap().put(conta.getCliente().getCpf(), conta.getCliente());

                } else {
                    conta = new Poupança(cliente);
                    System.out.println("Conta poupança criada!");
                    banco.getClienteMap().put(conta.getCliente().getCpf(), conta.getCliente());
                    cliente.adicionarConta(conta);
                }

            } else System.out.println("Conta já criada!");
        } else {
            System.out.println("Saindo...");
        }

        if (conta != null) {
            while (aux) {
                System.out.println("Selecione a opção que deseja realizar: ");
                System.out.println("1 - depositar");
                System.out.println("2 - saque");
                System.out.println("3 - transferir");
                System.out.println("4 - sair");
                int input = sc.nextInt();
                sc.nextLine();

                if (input == 1) {
                    System.out.println("Quanto deseja depositar ?");
                    conta.depositar(sc.nextDouble());

                } else if (input == 2) {
                    System.out.println("Quanto deseja sacar ?");
                    conta.sacar(sc.nextDouble());

                } else if (input == 3) {
                    System.out.println("Quanto deseja transferir ?");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Qual método: ");
                    System.out.println("DEBITO");
                    System.out.println("CREDITO");
                    System.out.println("TED");
                    System.out.println("PIX");
                    String n = sc.nextLine();

                    conta.transferir(cliente1.getListaDeConta().getFirst(), amount, Transferencia.valueOf(n));

                } else if (input == 4) {
                    aux = false;

                } else System.out.println("Opção Inválida!");
            }
        }
        System.out.println(cliente);
        System.out.println(cliente1);
    }
}
