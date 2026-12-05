package lista13.atividade1;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

public class teste {
    public static void main(String[] args) {
        ArrayList<departamento> departamentos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int resp = -1;

        while (resp != 0) {
            System.out.print("""
                1. Cadastrar novo Departamento
                2. Cadastrar novo funcionario (Buscar pela sigla do Departamento)
                3. Aplicar aumento aos funcionarios de um Departamento (Buscar pela sigla do Departamento)
                4. Listar funcionarios de um Departamento (Buscar pela sigla do Departamento)
                5. Listar todos os departamentos, o numero de funcionarios e o valor total da folha de pagamento
                6. Exibir a folha de pagamento
                0. Sair
                Resposta: """);

            resp = sc.nextInt();

            switch (resp) {
                case 1:
                    System.out.print("Informe o codigo do departamento: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Informe o nome do departamento: ");
                    String nomeDep = sc.nextLine();
                    System.out.print("Informe a sigla do departamento: ");
                    String sigla = sc.nextLine();

                    boolean existe = false;
                    for (departamento d : departamentos) {
                        if (d.getSigla().equalsIgnoreCase(sigla)) {
                            existe = true;
                        }
                    }

                    if (existe) {
                        System.out.println("Ja existe um departamento com a sigla " + sigla + "!");
                    } else {
                        departamento dep = new departamento(codigo, nomeDep, sigla);
                        departamentos.add(dep);
                        System.out.println("Departamento cadastrado com sucesso!");
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Informe a sigla do departamento: ");
                        String siglaBusca = sc.next();
                        boolean encontrado = false;

                        for (departamento d : departamentos) {
                            if (d.getSigla().equalsIgnoreCase(siglaBusca)) {
                                encontrado = true;

                                System.out.print("""
                                    Digite o tipo do funcionario:
                                    1. Gerente
                                    2. Assistente Administrativo
                                    3. Estagiario
                                    Resposta: """);
                                int tipo = sc.nextInt();

                                System.out.print("Informe a matricula: ");
                                int matricula = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Informe o nome: ");
                                String nome = sc.nextLine();
                                System.out.print("Informe o salario base: ");
                                double salarioBase = sc.nextDouble();

                                if (tipo == 1) {
                                    gerente g = new gerente(matricula, nome, salarioBase);
                                    d.adicionarFuncionario(g);
                                    System.out.println("Funcionario cadastrado com sucesso!");
                                } else if (tipo == 2) {
                                    assistenteAdministrativo a = new assistenteAdministrativo(matricula, nome, salarioBase);
                                    d.adicionarFuncionario(a);
                                    System.out.println("Funcionario cadastrado com sucesso!");
                                } else if (tipo == 3) {
                                    estagiario est = new estagiario(matricula, nome, salarioBase);
                                    d.adicionarFuncionario(est);
                                    System.out.println("Funcionario cadastrado com sucesso!");
                                } else {
                                    System.out.println("Tipo de funcionario invalido!");
                                }
                            }
                        }

                        if (!encontrado) {
                            throw new departamentoNaoEncontradoException("Departamento com a sigla " + siglaBusca + " nao encontrado!");
                        }
                    } catch (departamentoNaoEncontradoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (valorInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Informe a sigla do departamento: ");
                        String siglaBusca = sc.next();
                        boolean encontrado = false;

                        for (departamento d : departamentos) {
                            if (d.getSigla().equalsIgnoreCase(siglaBusca) && !d.getFuncionarios().isEmpty()) {
                                encontrado = true;
                                System.out.print("Informe o percentual de aumento: ");
                                double percentual = sc.nextDouble();

                                for (funcionario f : d.getFuncionarios()) {
                                    f.aplicarAumento(percentual);
                                    System.out.println("Novo salario base de " + f.getNome() + ": " + f.getSalarioBase());
                                }
                            }
                        }

                        if (!encontrado) {
                            throw new departamentoNaoEncontradoException("Nenhum funcionario pertence a sigla " + siglaBusca + "!");
                        }
                    } catch (departamentoNaoEncontradoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    } catch (valorInvalidoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Informe a sigla do departamento: ");
                        String siglaBusca = sc.next();
                        boolean encontrado = false;

                        for (departamento d : departamentos) {
                            if (d.getSigla().equalsIgnoreCase(siglaBusca) && !d.getFuncionarios().isEmpty()) {
                                encontrado = true;
                                System.out.println("Funcionarios do departamento " + d.getNome() + ":");
                                System.out.println("-----------------------------");
                                for (funcionario f : d.getFuncionarios()) {
                                    System.out.println("Matricula: " + f.getMatricula());
                                    System.out.println("Nome: " + f.getNome());
                                    System.out.println("Cargo: " + f.getClass().getSimpleName());
                                    System.out.println("Salario base: " + f.getSalarioBase());
                                    System.out.println("Salario: " + f.calcularSalario());
                                    System.out.println("-----------------------------");
                                }
                            }
                        }

                        if (!encontrado) {
                            throw new departamentoNaoEncontradoException("Nenhum funcionario pertence a sigla " + siglaBusca + "!");
                        }
                    } catch (departamentoNaoEncontradoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 5:
                    if (departamentos.isEmpty()) {
                        System.out.println("Nenhum departamento cadastrado!");
                    } else {
                        System.out.println("Departamentos cadastrados:");
                        System.out.println("-----------------------------");
                        for (departamento d : departamentos) {
                            System.out.println("Codigo: " + d.getCodigo());
                            System.out.println("Nome: " + d.getNome());
                            System.out.println("Sigla: " + d.getSigla());
                            System.out.println("Numero de funcionarios: " + d.getFuncionarios().size());
                            System.out.println("Total da folha de pagamento: " + d.calcularFolha());
                            System.out.println("-----------------------------");
                        }
                    }
                    break;
                case 6:
                    double totalGeral = 0;
                    System.out.println("Folha de pagamento:");
                    System.out.println("-----------------------------");
                    for (departamento d : departamentos) {
                        for (funcionario f : d.getFuncionarios()) {
                            System.out.println("Nome: " + f.getNome() + " | Salario: " + f.calcularSalario());
                            totalGeral += f.calcularSalario();
                        }
                    }
                    System.out.println("-----------------------------");
                    System.out.println("Total geral: " + totalGeral);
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
