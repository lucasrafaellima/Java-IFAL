package lista14.atividade2;

public class cliente {
    private int cpf;
    private String nome;
    private String email;

    public cliente(int cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }

    public int getCpf() {
        return this.cpf;
    }

}
