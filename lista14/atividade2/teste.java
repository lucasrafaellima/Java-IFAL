package lista14.atividade2;

import java.util.Scanner;
import java.util.Locale;
import java.util.ArrayList;

public class teste {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        ArrayList<conta> contas = new ArrayList<>();

        int resp = -1;

        while (resp != 0) {
            System.out.print("""
                1. Cadastrar nova conta
                2. Realizar Saque
                3. Realizar um Depósito
                4. Transferir valores entre duas contas
                5. Atualizar todas as contas
                0. Sair
                Resposta: """);
            resp = sc.nextInt();

            switch(resp) {
                case 1:
                    System.out.print("""
                        Informe o tipo de conta que deseja abrir:
                        1. Conta Poupança
                        2. Conta Corrente
                        resposta: """);
                        int tipoConta = sc.nextInt();
                        System.out.print("Informe o cpf do cliente: ");
                        int cpfCliente = sc.nextInt();
                        System.out.print("Informe o nome do cliente: ");
                        sc.nextLine();
                        String nomeCliente = sc.nextLine();
                        System.out.print("Informe o email do cliente: ");
                        String emailCliente = sc.nextLine();
                        System.out.print("Informe o numero da conta: ");
                        int numConta = sc.nextInt();
                        System.out.print("Informe a taxa da conta: ");
                        double taxaConta = sc.nextDouble();
                        System.out.print("Informe o saldo da conta: ");
                        double saldoConta = sc.nextDouble();

                        cliente clientes = new cliente(cpfCliente, nomeCliente, emailCliente);

                        if (tipoConta == 1) {
                            contas.add(new contaPoupanca(clientes, numConta, taxaConta, saldoConta));
                            System.out.println("Conta poupanca cadastrada!");
                        } else if (tipoConta == 2) {
                            contas.add(new contaCorrente(clientes, numConta, taxaConta, saldoConta));
                            System.out.println("Conta corrente cadastrada!");
                        } else {
                            System.out.println("Tipo de conta invalida");
                        }
                        break;
                case 2:
                    try {
                        System.out.print("Informe o cpf: ");
                        int cpfBusca = sc.nextInt();
                        for (conta c: contas) {
                            if (c.getClientes().getCpf() == cpfBusca) {
                                System.out.print("Digite para debitar: ");
                                double valor = sc.nextDouble();
                                c.debitar(valor);
                            }
                        }
                    } catch(ValorInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch(SaldoInsuficienteException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Informe o CPF: ");
                        int cpfBusca = sc.nextInt();
                        for (conta c: contas) {
                            if (c.getClientes().getCpf() == cpfBusca) {
                                System.out.print("Informe o valor a creditar: ");
                                double dep = sc.nextDouble();
                                c.creditar(dep);
                            }
                        }
                    } catch(ValorInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Digite o cpf da conta que vai transferir: ");
                    int cpfTrans = sc.nextInt();
                    System.out.print("Digite o cpf da conta que vai receber: ");
                    int cpfReceb = sc.nextInt();

                    try {

                        for (conta c: contas) {
                            if (c.getClientes().getCpf() == cpfTrans) {
                                System.out.print("Digite o valor da transferencia: ");
                                double valor = sc.nextDouble();
                                for (conta c1: contas) {
                                    if (c1.getClientes().getCpf() == cpfReceb) {
                                        c1.creditar(valor);
                                        c.debitar(valor);
                                    }
                                }
                            }
                        }
                    } catch(SaldoInsuficienteException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch(ValorInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 5:
                    for (conta c: contas) {
                        c.atualizar();
                    }
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida! Digite novamente!");
                    break;
            }

        }

    }
}
