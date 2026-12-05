package lista12.atividade1;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

public class teste {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        ArrayList<conta> contas = new ArrayList<>();

        int resp = -1;

        while (resp != 0) {
            System.out.print("""
                1. Abrir conta (Informa o tipo de conta)
                2. Creditar (Buscar pelo número da conta)
                3. Debitar (Buscar pelo número da conta)
                4. Exibir Informações da conta (Buscar pelo número da conta)
                5. Atualizar todas as contas (Percorrer as contas e chamar o método atualizar)
                0. Sair
                Resposta: """);

                resp = sc.nextInt();

                switch(resp) {
                    case 1:
                        try {
                            System.out.print("""
                                Informe o tipo de conta que deseja abrir:
                                1. Conta Poupança
                                2. Conta Renda Fixa
                                3. Conta Investimento
                                4. Conta Empresarial
                                Resposta:   """);
                            int tipoConta = sc.nextInt();
                            
                            System.out.print("Informe o numero da conta: ");
                            int numConta = sc.nextInt();

                            for (conta c: contas) {
                                if (c.getNum() == numConta) {
                                    throw new contaJaExistenteException("Conta já existente.");
                                }
                            }

                            System.out.print("Informe o numero da agencia: ");
                            int numAgencia = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Informe o nome do cliente: ");
                            String nomeCliente = sc.nextLine();
                            System.out.print("Informe o saldo inicial: ");
                            double saldoInicial = sc.nextDouble();

                            if (tipoConta == 1) {
                                contaPoupanca contaPoup = new contaPoupanca(numConta, numAgencia, nomeCliente, saldoInicial);
                                contas.add(contaPoup);
                            } else if (tipoConta == 2) {
                                contaRendaFixa contaRF = new contaRendaFixa(numConta, numAgencia, nomeCliente, saldoInicial);
                                contas.add(contaRF);
                            } else if (tipoConta == 3) {
                                contaInvestimento contaInv = new contaInvestimento(numConta, numAgencia, nomeCliente, saldoInicial);
                                contas.add(contaInv);
                            } else if (tipoConta == 4) {
                                contaEmpresarial contaEmp = new contaEmpresarial(numConta, numAgencia, nomeCliente, saldoInicial);
                                contas.add(contaEmp);
                            }

                        } catch (contaJaExistenteException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }

                        break;
                    case 2:
                        try {
                            System.out.print("Informe o numero da conta: ");
                            int numContaCredito = sc.nextInt();
                            for (conta c : contas) {
                                if (c.getNum() == numContaCredito) {
                                    System.out.print("Informe o valor a ser creditado: ");
                                    double valorCredito = sc.nextDouble();
                                    c.creditar(valorCredito);
                                }
                            }
                        } catch (valorInvalidoException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    case 3:
                        try {
                            System.out.print("Informe o numero da conta: ");
                            int numContaDebito = sc.nextInt();
                            for (conta c: contas) {
                                if (c.getNum() == numContaDebito) {
                                    System.out.print("Informe o valor a ser debitado: ");
                                    double valorDebito = sc.nextDouble();
                                    c.debitar(valorDebito);
                                }
                            }
                        } catch (saldoInsuficienteException e) {
                            System.out.println("Erro: " + e.getMessage());
                        } 
                        break;
                    case 4:
                        try {
                            System.out.print("Informe o numero da conta: ");
                            int numContaInfo = sc.nextInt();
                            boolean encontrada = false;
                            for (conta c: contas) {
                                if (c.getNum() == numContaInfo) {
                                    System.out.println("-----------------------------------");
                                    System.out.println("Numero da conta: " + c.getNum());
                                    System.out.println("Numero da agencia: " + c.getAgencia());
                                    System.out.println("Nome do cliente: " + c.getNomeCliente());
                                    System.out.println("Saldo: " + c.getSaldo());
                                    System.out.println("Tipo da conta: " + c.getClass().getSimpleName());
                                    System.out.println("-----------------------------------");
                                    encontrada = true;
                                }
                            }

                            if (!encontrada) {
                                throw new contaNaoEncontradaException("Conta não encontrada.");
                            }
                        } catch (contaNaoEncontradaException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    case 5:
                        for (conta c: contas) {
                            System.out.println("--------------------------------------");
                            System.out.println("Atualizando conta " + c.getNum() + "...");
                            c.atualizar();
                            System.out.println("--------------------------------------");
                        }
                        System.out.println("Todas as contas foram atualizadas com sucesso!");
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Valor errado, digite novamente!");
                        break;
                }
        }
        sc.close();

    }
}
