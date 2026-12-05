package lista13.atividade2;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

public class teste {
    public static void main(String[] args) {
        ArrayList<cliente> clientes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int resp = -1;

        while (resp != 0) {
            System.out.print("""
                1. Registrar um novo pagamento (Cartao de Credito, PIX ou Boleto)
                2. Listar todos os pagamentos registrados de um cliente (Buscar pelo nome do Cliente)
                3. Exibir o cliente com maior volume de compras realizadas
                4. Cadastrar novo cliente
                0. Sair
                Resposta: """);

            resp = sc.nextInt();

            switch (resp) {
                case 1:
                    try {
                        System.out.print("Informe o CPF do cliente: ");
                        String cpfBusca = sc.next();
                        if (cpfBusca.length() != 11) {
                            throw new cpfInvalidoException("O CPF deve possuir 11 digitos.");
                        }

                        boolean encontrado = false;
                        for (cliente c : clientes) {
                            if (c.getCpf().equals(cpfBusca)) {
                                encontrado = true;

                                System.out.print("""
                                    Digite a forma de pagamento:
                                    1. Cartao de Credito
                                    2. PIX
                                    3. Boleto
                                    Resposta: """);
                                int tipo = sc.nextInt();

                                System.out.print("Informe o codigo da transacao: ");
                                int codigo = sc.nextInt();
                                System.out.print("Informe o valor da compra: ");
                                double valor = sc.nextDouble();
                                System.out.print("Informe a data do pagamento (dd/mm/aaaa): ");
                                String data = sc.next();

                                if (tipo == 1) {
                                    System.out.print("Informe a quantidade de parcelas (1 a 12): ");
                                    int parcelas = sc.nextInt();
                                    if (parcelas < 1 || parcelas > 12) {
                                        System.out.println("Quantidade de parcelas invalida!");
                                    } else {
                                        pagamentoCartao cartao = new pagamentoCartao(codigo, valor, data, parcelas);
                                        c.adicionarPagamento(cartao);
                                        System.out.println("Pagamento registrado com sucesso!");
                                    }
                                } else if (tipo == 2) {
                                    pagamentoPix pix = new pagamentoPix(codigo, valor, data);
                                    c.adicionarPagamento(pix);
                                    System.out.println("Pagamento registrado com sucesso!");
                                } else if (tipo == 3) {
                                    System.out.print("Informe a quantidade de dias para o vencimento: ");
                                    int dias = sc.nextInt();
                                    if (dias < 0) {
                                        System.out.println("Quantidade de dias invalida!");
                                    } else {
                                        pagamentoBoleto boleto = new pagamentoBoleto(codigo, valor, data, dias);
                                        c.adicionarPagamento(boleto);
                                        System.out.println("Pagamento registrado com sucesso!");
                                    }
                                } else {
                                    System.out.println("Forma de pagamento invalida!");
                                }
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Cliente nao encontrado! Cadastre o cliente primeiro (opcao 4).");
                        }
                    } catch (cpfInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (valorInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 2:
                    sc.nextLine();
                    System.out.print("Informe o nome do cliente: ");
                    String nomeBusca = sc.nextLine();
                    boolean achou = false;

                    for (cliente c : clientes) {
                        if (c.getNome().equalsIgnoreCase(nomeBusca)) {
                            achou = true;
                            if (c.getPagamentos().isEmpty()) {
                                System.out.println("O cliente " + c.getNome() + " nao possui pagamentos registrados.");
                            } else {
                                System.out.println("Pagamentos de " + c.getNome() + ":");
                                System.out.println("-----------------------------");
                                for (pagamento p : c.getPagamentos()) {
                                    System.out.println("Codigo da transacao: " + p.getCodigoTransacao());
                                    System.out.println("Forma de pagamento: " + p.getClass().getSimpleName());
                                    System.out.println("Data do pagamento: " + p.getDataPagamento());
                                    System.out.println("Valor da compra: " + p.getValorCompra());
                                    System.out.println("Valor final: " + p.calcularValorFinal());
                                    System.out.println("-----------------------------");
                                }
                            }
                        }
                    }

                    if (!achou) {
                        System.out.println("Cliente nao encontrado!");
                    }
                    break;
                case 3:
                    double maiorValor = 0;
                    String nomeMaior = "";
                    String cpfMaior = "";

                    for (cliente c : clientes) {
                        if (c.calcularTotalCompras() > maiorValor) {
                            maiorValor = c.calcularTotalCompras();
                            nomeMaior = c.getNome();
                            cpfMaior = c.getCpf();
                        }
                    }

                    if (maiorValor == 0) {
                        System.out.println("Nenhum pagamento registrado!");
                    } else {
                        System.out.println("Cliente com maior volume de compras:");
                        System.out.println("Nome: " + nomeMaior);
                        System.out.println("CPF: " + cpfMaior);
                        System.out.println("Total de compras: " + maiorValor);
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Informe o CPF do cliente (somente numeros): ");
                        String cpf = sc.next();
                        sc.nextLine();
                        System.out.print("Informe o nome do cliente: ");
                        String nome = sc.nextLine();

                        for (cliente c : clientes) {
                            if (c.getCpf().equals(cpf)) {
                                throw new clienteDuplicadoException("Ja existe um cliente cadastrado com o CPF " + cpf + ".");
                            }
                        }

                        cliente novo = new cliente(cpf, nome);
                        clientes.add(novo);
                        System.out.println("Cliente cadastrado com sucesso!");
                    } catch (cpfInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (clienteDuplicadoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida! Informe um valor correto!");
                    break;
            }
        }

        sc.close();
    }
}
