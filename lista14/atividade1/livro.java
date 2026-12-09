package lista14.atividade1;

import java.util.ArrayList;

public class livro {
    private int isbn;
    private String titulo;
    private int anoPublicacao;
    private ArrayList<autor> autores;
    private ArrayList<editora> editoras;

    public livro(int isbn, String titulo, int anoPublicacao, ArrayList<autor> autores, ArrayList<editora> editoras) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autores = autores;
        this.editoras = editoras;
    }

    public int getAnoPublicacao() {
        return this.anoPublicacao;
    }

    public int getIsbn() {
        return this.isbn;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public ArrayList<autor> getAutores() {
        return this.autores;
    }

    public ArrayList<editora> getEditoras() {
        return this.editoras;
    }

}