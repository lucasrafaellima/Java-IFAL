package lista14.atividade1;

public class autor {
    private String nome;
    private String nacionalidade;
    private int anoNascimento;

    public autor(String nome, String nacionalidade, int anoNascimento) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.anoNascimento = anoNascimento;
    }

    public String getNome() {
        return this.nome;
    }

    public String getNacionalidade() {
        return this.nacionalidade;
    }

    public int getAnoNascimento() {
        return this.anoNascimento;
    }

}
