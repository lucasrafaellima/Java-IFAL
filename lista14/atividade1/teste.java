package lista14.atividade1;

import java.util.Scanner;
import java.util.Locale;
import java.util.ArrayList;

public class teste {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int resp = -1;

        ArrayList<livro> livros = new ArrayList<>();
        ArrayList<autor> autores = new ArrayList<>();
        ArrayList<editora> editoras = new ArrayList<>();


        while (resp != 0) {
            System.out.print("""
                1. Cadastrar Livro (Incluindo o Autor e a Editora)
                2. Buscar Livro por ISBN
                3. Buscar Livros por Editora (Nome da editora)
                4. Buscar Livros por Autor (Nome do autor)
                0. Sair do Sistema
                Resposta: """);
            resp = sc.nextInt();

            switch(resp) {
                case 1:
                    try {
                        System.out.print("Digite o ISBN do livro: ");
                        int isbn = sc.nextInt();
                        sc.nextLine();

                        for (livro l: livros) {
                            if (l.getIsbn() == isbn) {
                                throw new ISBNDuplicadoException("ISBN dulicado! Livro ja cadastrado.");
                            }
                        }
                        System.out.print("Digite o titulo do livro: ");
                        String titulo = sc.nextLine();
                        System.out.print("Digite o ano de publicacao do livro: ");
                        int anoPublicacao = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Digite o nome do autor: ");
                        String nomeAutor = sc.nextLine();
                        System.out.print("Digite a nacionalidade do autor: ");
                        String nacionalidadeAutor = sc.nextLine();
                        System.out.print("Digite o ano de nascimento do autor: ");
                        int anoNascimentoAutor = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Digite o codigo da editora: ");
                        String codigoEditora = sc.nextLine();
                        System.out.print("Digite o nome da instituicao da editora: ");
                        String nomeInstituicaoEditora = sc.nextLine();
                        System.out.print("Digite o pais de origem da editora: ");
                        String paisOrigemEditora = sc.nextLine();
                        System.out.print("Digite o ano de fundacao da editora: ");
                        String anoFundacaoEditora = sc.nextLine();

                        autores.add(new autor(nomeAutor, nacionalidadeAutor, anoNascimentoAutor));

                        editoras.add(new editora(codigoEditora, nomeInstituicaoEditora, paisOrigemEditora, anoFundacaoEditora));

                        livros.add(new livro(isbn, titulo, anoPublicacao, autores, editoras));
                    
                    } catch(Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }

                    break;
                case 2:
                    try {
                        boolean encontrado = false;
                        System.out.print("Digite o ISBN do livro que deseja buscar: ");
                        int isbnBusca = sc.nextInt();
                        for (livro l: livros) {
                            if (l.getIsbn() == isbnBusca) {
                                System.out.println("Titulo: " + l.getTitulo());
                                System.out.println("Ano de Publicacao: " + l.getAnoPublicacao());
                                System.out.println("Autor: ");
                                encontrado = true;
                                for (autor a: l.getAutores()) {
                                    System.out.println("Nome: " + a.getNome());
                                    System.out.println("Nacionalidade: " + a.getNacionalidade());
                                    System.out.println("Ano de Nascimento: " + a.getAnoNascimento());
                                }
                                System.out.println("Editora: ");
                                for (editora e: l.getEditoras()) {
                                    System.out.println("Codigo: " + e.getCodigo());
                                    System.out.println("Nome da Instituicao: " + e.getNomeInstituicao());
                                    System.out.println("Pais de Origem: " + e.getPaisOrigem());
                                    System.out.println("Ano de Fundacao: " + e.getAnoFundacao());
                                }

                            }
                        }

                        if (!encontrado) {
                            throw new LivroNaoEncontradoException("Livro nao encontrado!");
                        }

                    } catch(Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Digite o nome da editora que deseja buscar: ");
                    String nomeEditoraBusca = sc.nextLine();
                    for (editora e: editoras) {
                        if (e.getNomeInstituicao().equalsIgnoreCase(nomeEditoraBusca)) {
                            System.out.println("Codigo: " + e.getCodigo());
                            System.out.println("Nome da Instituicao: " + e.getNomeInstituicao());
                            System.out.println("Pais de Origem: " + e.getPaisOrigem());
                            System.out.println("Ano de Fundacao: " + e.getAnoFundacao());

                            for (livro l: livros) {
                                if (l.getEditoras().contains(e)) {
                                    System.out.println("Titulo: " + l.getTitulo());
                                    System.out.println("Ano de publicacao: " + l.getAnoPublicacao());
                                    System.out.println("ISBN: " + l.getIsbn());
                                    for (autor a: l.getAutores()) {
                                        System.out.println("Nome: " + a.getNome());
                                        System.out.println("Nacionalidade: " + a.getNacionalidade());
                                        System.out.println("Ano de Nascimento: " + a.getAnoNascimento());
                                    }
                                }
                            }

                        }
                    }
                    break;
                case 4:
                    System.out.print("Digite o nome do autor que deseja buscar: ");
                    String nomeAutorBusca = sc.nextLine();
                    for (autor a: autores) {
                        System.out.println("Nome: " + a.getNome());
                        System.out.println("Nacionalidade: " + a.getNacionalidade());
                        System.out.println("Ano de Nascimento: " + a.getAnoNascimento());
                        System.out.println("Livros do autor: ");
                        for (livro l: livros) {
                            if (l.getAutores().contains(a)) {
                                System.out.println("Titulo: " + l.getTitulo());
                                System.out.println("Ano de publicacao: " + l.getAnoPublicacao());
                                System.out.println("ISBN: " + l.getIsbn());
                                System.out.println("Editora: ");
                                for (editora e: l.getEditoras()) {
                                    System.out.println("Codigo: " + e.getCodigo());
                                    System.out.println("Nome da Instituicao: " + e.getNomeInstituicao());
                                    System.out.println("Pais de Origem: " + e.getPaisOrigem());
                                    System.out.println("Ano de Fundacao: " + e.getAnoFundacao());
                                }
                            }
                        }
                    }
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }

        }

    }
}
